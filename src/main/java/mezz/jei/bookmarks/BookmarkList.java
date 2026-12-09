package mezz.jei.bookmarks;

import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IIngredientType;
import mezz.jei.autocrafting.IngredientUtil;
import mezz.jei.autocrafting.RecipeBookmarkGroup;
import mezz.jei.config.Config;
import mezz.jei.gui.ingredients.IIngredientListElement;
import mezz.jei.gui.overlay.IIngredientGridSource;
import mezz.jei.gui.overlay.bookmarks.group.BookmarkGroupOrganizer;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.ingredients.group.CollapsedGroupIngredient;
import mezz.jei.util.Log;
import mezz.jei.util.PathUtil;
import org.apache.commons.io.IOUtils;

import javax.annotation.Nullable;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Collectors;

@SuppressWarnings("rawtypes")
public class BookmarkList implements IIngredientGridSource {
	private static final String MARKER_GROUP = "B:";
	private static final String MARKER_RECIPE_GROUP = "R:";
	/** Written after {@link #MARKER_RECIPE_GROUP} when that group is collapsed. Older versions log and skip it. */
	private static final String MARKER_RECIPE_GROUP_COLLAPSED = "R:collapsed";

	private final List<BookmarkGroup> list = new LinkedList<>();
	private final IngredientRegistry ingredientRegistry;
	private final List<IIngredientGridSource.Listener> listeners = new ArrayList<>();
	private final List<Consumer<BookmarkItem<?>>> additionListeners = new ArrayList<>();
	private int nextId = 0;
	private BookmarkGroupOrganizer bookmarkGroupOrganizer;

	public BookmarkList(IngredientRegistry ingredientRegistry) {
		this.ingredientRegistry = ingredientRegistry;
	}

	public <T> boolean add(BookmarkItem<T> ingredient) {
		return add(ingredient, Config.isAddingBookmarksToFront());
	}

	public boolean add(BookmarkGroup group) {
		return add(group, false);
	}

	public boolean add(BookmarkGroup group, boolean addToFront) {
		if (addToFront) {
			list.add(0, group);
		} else {
			list.add(group);
		}
		for (BookmarkItem<?> item : group.getItems()) {
			notifyListenersOfAddition(item);
		}
		notifyListenersOfChange();
		saveBookmarks();
		return true;
	}

	public <T> boolean addToNewGroup(BookmarkItem<T> ingredient, boolean addToFront) {
		BookmarkItem<T> normalized = IngredientUtil.normalizeBookmark(ingredient);
		BookmarkGroup group = new BookmarkGroup(nextId++);
		if (!group.addItem(normalized)) {
			return false;
		}
		return add(group, addToFront);
	}

	public <T> boolean add(BookmarkItem<T> ingredient, boolean addToFront) {
		BookmarkItem<T> normalized = IngredientUtil.normalizeBookmark(ingredient);
		boolean alreadyExists = normalized.getIngredient() instanceof CollapsedGroupIngredient
				? groupContains(getAddingGroup(addToFront), normalized)
				: contains(normalized);
		if (!alreadyExists) {
			if (addToLists(normalized, addToFront)) {
				notifyListenersOfAddition(normalized);
				notifyListenersOfChange();
				saveBookmarks();
				return true;
			}
		} else {
			// avoid boolean expression short-circuiting
			boolean flag1 = remove(normalized, true);
			boolean flag2 = addToLists(normalized, addToFront);
			if (flag1 || flag2) {
				notifyListenersOfChange();
				saveBookmarks();
				return true;
			}
		}
		return false;
	}

	@Deprecated
	public <T> boolean add(T ingredient) {
		return add(ingredient, false);
	}

	@Deprecated
	public <T> boolean add(T ingredient, boolean forceFront) {
		StackTraceElement caller = Thread.currentThread().getStackTrace()[2];
		Log.get().error("Deprecated BookmarkList#add method called. Use BookmarkList#add(BookmarkItem<T>) instead. Caller: {}#{}", caller.getClassName(), caller.getMethodName());
		return add(new BookmarkItem<>(ingredient), forceFront);
	}


	/**
	 * Identifies a bookmark for the purpose of spotting duplicates.
	 * <p>
	 * This is the full id, including metadata and NBT, rather than the ordinary one.
	 * player already had.
	 */
	private String bookmarkUid(Object ingredient) {
		IIngredientHelper<Object> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredient);
		return ingredientHelper.getFullUniqueId(ingredient);
	}

	private boolean groupContains(BookmarkGroup group, BookmarkItem<?> item) {
		String uid = bookmarkUid(item);
		for (BookmarkItem<?> existing : group.getItems()) {
			if (item == existing) {
				return true;
			}
			if (existing != null && existing.getClass() == item.getClass()) {
				if (uid.equals(bookmarkUid(existing))) {
					return true;
				}
			}
		}
		return false;
	}

	private boolean contains(Object ingredient) {
		// We cannot assume that ingredients have a working equals() implementation. Even ItemStack doesn't have one...
		String uid = bookmarkUid(ingredient);

		for (BookmarkGroup group : list) {
			for (BookmarkItem existing : group.getItems()) {
				if (ingredient == existing) {
					return true;
				}
				if (existing != null && existing.getClass() == ingredient.getClass()) {
					if (uid.equals(bookmarkUid(existing))) {
						return true;
					}
				}
			}
		}
		return false;
	}

	public boolean remove(Object ingredient) {
		return remove(ingredient, false);
	}

	public boolean remove(Object ingredient, boolean looseEqualCheck) {
		for (BookmarkGroup group : list) {
			for (int i = 0; i < group.getItems().size(); i++) {
				BookmarkItem existing = group.getItems().get(i);
				if (looseEqualCheck) {
					String id1 = ingredientRegistry.getIngredientHelper(ingredient).getUniqueId(ingredient);
					String id2 = ingredientRegistry.getIngredientHelper(existing).getUniqueId(existing);
					if (id1.equals(id2)) {
						removeItemFromGroup(group, existing);
						return true;
					}
				}
				if (ingredient == existing) {
					removeItemFromGroup(group, existing);
					return true;
				}
			}
		}
		return false;
	}

	private void removeItemFromGroup(BookmarkGroup group, BookmarkItem<?> item) {
		group.removeItem(item);
		if (group.items.isEmpty() && !containsAnyAddableGroups()) {
			list.remove(group);
		}
		notifyListenersOfChange();
		saveBookmarks();
	}

	private boolean containsAnyAddableGroups() {
		return this.list.stream().anyMatch(BookmarkGroup::acceptsChanges);
	}

	public void saveBookmarks() {
		List<String> strings = new ArrayList<>();
		for (BookmarkGroup group : list) {
			if (group instanceof RecipeBookmarkGroup) {
				strings.add(MARKER_RECIPE_GROUP);
				if (((RecipeBookmarkGroup) group).isCollapsedPreference()) {
					strings.add(MARKER_RECIPE_GROUP_COLLAPSED);
				}
			} else {
				strings.add(MARKER_GROUP);
			}
			for (BookmarkItem<?> item : group.getItems()) {
				String serialized = item.serialize();
				if (serialized == null) {
					continue;
				}
				strings.add(serialized);
			}
		}

		File file = Config.getBookmarkFile();
		if (file != null) {
			try {
				PathUtil.writeUsingTempFile(file.toPath(), strings);
			} catch (IOException e) {
				Log.get().error("Failed to save bookmarks list to file {}", file, e);
			}
		}
	}

	private static <T> String getUid(IIngredientListElement<T> element) {
		IIngredientHelper<T> ingredientHelper = element.getIngredientHelper();
		return ingredientHelper.getUniqueId(element.getIngredient());
	}

	public void loadBookmarks() {
		File file = Config.getBookmarkFile();
		if (file == null || !file.exists()) {
			return;
		}
		List<String> ingredientJsonStrings = new ArrayList<>();
		try (FileReader reader = new FileReader(file)) {
			String contents = IOUtils.toString(reader);
			boolean quoted = false;
			boolean escaped = false;
			int start = 0;
			for (int i = 0; i < contents.length(); i++) {
				char character = contents.charAt(i);
				if (quoted) {
					if (escaped) {
						escaped = false;
					} else if (character == '\\') {
						escaped = true;
					} else if (character == '"') {
						quoted = false;
					}
				} else if (character == '"') {
					quoted = true;
				} else if (character == '\n' || character == '\r') {
					// NBT strings can contain literal line breaks, including blank book pages.
					if (i > start) {
						ingredientJsonStrings.add(contents.substring(start, i));
					}
					start = i + 1;
				}
			}
			if (start < contents.length()) {
				ingredientJsonStrings.add(contents.substring(start));
			}
		} catch (IOException e) {
			Log.get().error("Failed to load bookmarks from file {}", file, e);
			return;
		}

		Collection<IIngredientType> otherIngredientTypes = new ArrayList<>(ingredientRegistry.getRegisteredIngredientTypes());
		otherIngredientTypes.remove(VanillaTypes.ITEM);

		list.clear();
		BookmarkGroup group = new BookmarkGroup(nextId++);
		for (String ingredientJsonString : ingredientJsonStrings) {
			BookmarkItem<?> item = BookmarkItem.deserialize(ingredientJsonString, otherIngredientTypes);
			if (item != null) {
				group.addItemInternal(item); // Don't cause recipe chains to update
			} else if (ingredientJsonString.equals(MARKER_GROUP)) {
				if (!group.items.isEmpty()) {
					list.add(group);
				}
				group = new BookmarkGroup(nextId++);
			} else if (ingredientJsonString.equals(MARKER_RECIPE_GROUP)) {
				if (!group.items.isEmpty()) {
					list.add(group);
				}
				group = new RecipeBookmarkGroup(nextId++);
			} else if (ingredientJsonString.equals(MARKER_RECIPE_GROUP_COLLAPSED)) {
				if (group instanceof RecipeBookmarkGroup) {
					((RecipeBookmarkGroup) group).setCollapsed(true);
				}
			} else {
				Log.get().error("Failed to load unknown bookmarked ingredient:\n{}", ingredientJsonString);
			}
		}
		if (!group.items.isEmpty()) {
			list.add(group);
		}
		for (BookmarkGroup newGroup : list) {
			newGroup.finishLoading();
		}
		//notifyListenersOfChange();
	}

	public BookmarkGroup getBookmarkGroup(int id) {
		for (BookmarkGroup group : list) {
			if (group.id == id) {
				return group;
			}
		}
		return null;
	}

	public boolean removeGroup(BookmarkGroup group) {
		if (list.remove(group)) {
			notifyListenersOfChange();
			saveBookmarks();
			return true;
		}
		return false;
	}

	private boolean addToLists(BookmarkItem<?> ingredient, boolean addToFront) { // false = stackT ingredient, boolean addToFront) {
		return getAddingGroup(addToFront).addItem(ingredient, addToFront);
	}

	private BookmarkGroup getAddingGroup(boolean front) {
		if (list.isEmpty()) {
			list.add(new BookmarkGroup(nextId++));
		}
		if (front) {
			BookmarkGroup group = list.get(0);
			if (group.acceptsChanges()) {
				return group;
			} else {
				list.add(0, new BookmarkGroup(nextId++));
				return list.get(0);
			}
		} else {
			BookmarkGroup group = list.get(list.size() - 1);
			if (group.acceptsChanges()) {
				return group;
			}
			list.add(new BookmarkGroup(nextId++));
			return list.get(list.size() - 1);
		}
	}

	@Override
	public List<IIngredientListElement> getIngredientList() {
		return this.list.stream()
				.flatMap(group -> group.getIngredientListElements().stream())
				.collect(Collectors.toList());
	}

	@Override
	public int size() {
		// Counted per group rather than via getIngredientList, which the overlay calls while drawing and
		// which would otherwise merge every group into a throwaway list once a frame.
		int size = 0;
		for (BookmarkGroup group : this.list) {
			size += group.getIngredientListElements().size();
		}
		return size;
	}

	public boolean isEmpty() {
		for (BookmarkGroup group : this.list) {
			if (!group.getIngredientListElements().isEmpty()) {
				return false;
			}
		}
		return true;
	}

	@Override
	public void addListener(IIngredientGridSource.Listener listener) {
		listeners.add(listener);
	}

	public void addAdditionListener(Consumer<BookmarkItem<?>> listener) {
		additionListeners.add(listener);
	}

	public void notifyListenersOfAddition(BookmarkItem<?> item) {
		for (Consumer<BookmarkItem<?>> listener : additionListeners) {
			listener.accept(item);
		}
	}

	public void notifyListenersOfChange() {
		for (IIngredientGridSource.Listener listener : listeners) {
			listener.onChange();
		}
	}

	public int nextId() {
		return nextId++;
	}

	@Nullable
	public BookmarkGroupOrganizer getGroupOrganizer() {
		return bookmarkGroupOrganizer;
	}

	public void setGroupOrganizer(BookmarkGroupOrganizer bookmarkGroupOrganizer) {
		this.bookmarkGroupOrganizer = bookmarkGroupOrganizer;
	}

	public int getBookmarkIndex(int id) {
		for (int index = 0; index < list.size(); index++) {
			if (list.get(index).id == id) {
				return index;
			}
		}
		return -1;
	}

	public boolean moveGroup(BookmarkGroup group, boolean up) {
		int groupIndex = getBookmarkIndex(group.id);
		if (up && groupIndex > 0) {
			Collections.swap(list, groupIndex, groupIndex - 1);
			notifyListenersOfChange();
			saveBookmarks();
			return true;
		} else if (!up && groupIndex < list.size() - 1) {
			Collections.swap(list, groupIndex, groupIndex + 1);
			notifyListenersOfChange();
			saveBookmarks();
			return true;
		}
		return false;
	}

	public void swapGroups(int first, int second) {
		int firstIndex = getBookmarkIndex(first);
		int secondIndex = getBookmarkIndex(second);
		Collections.swap(list, firstIndex, secondIndex);
		notifyListenersOfChange();
		saveBookmarks();
	}

	public List<BookmarkGroup> getBookmarkGroupsInternal() {
		return list;
	}
}
