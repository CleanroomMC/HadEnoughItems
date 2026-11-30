package mezz.jei.recipes;

import mezz.jei.util.Log;
import net.minecraft.inventory.Container;

import com.google.common.collect.ImmutableTable;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import mezz.jei.api.recipe.transfer.IRecipeTransferInfo;
import mezz.jei.api.recipe.transfer.IRecipeTransferRegistry;
import mezz.jei.collect.Table;
import mezz.jei.config.Config;
import mezz.jei.config.Constants;
import mezz.jei.startup.StackHelper;
import mezz.jei.transfer.BasicRecipeTransferHandler;
import mezz.jei.transfer.BasicRecipeTransferInfo;
import mezz.jei.util.ErrorUtil;

import java.util.Map;

public class RecipeTransferRegistry implements IRecipeTransferRegistry {
	private final Table<Class, String, IRecipeTransferHandler> recipeTransferHandlers = Table.hashBasedTable();
	private final Map<Class<? extends Container>, Object2IntMap<String>> outputSlotOverrides = new Reference2ObjectOpenHashMap<>();
	private final StackHelper stackHelper;
	private final IRecipeTransferHandlerHelper handlerHelper;

	public RecipeTransferRegistry(StackHelper stackHelper, IRecipeTransferHandlerHelper handlerHelper) {
		this.stackHelper = stackHelper;
		this.handlerHelper = handlerHelper;
	}

	public void mergeFrom(RecipeTransferRegistry registry) {
		for (Class containerClass : registry.recipeTransferHandlers.rowKeySet()) {
			recipeTransferHandlers.getRow(containerClass).putAll(registry.recipeTransferHandlers.getRow(containerClass));
		}
		for (Map.Entry<Class<? extends Container>, Object2IntMap<String>> row : registry.outputSlotOverrides.entrySet()) {
			for (Object2IntMap.Entry<String> entry : row.getValue().object2IntEntrySet()) {
				overrideOutputSlot(row.getKey(), entry.getKey(), entry.getIntValue());
			}
		}
	}

	@Override
	public <C extends Container> void addRecipeTransferHandler(Class<C> containerClass, String recipeCategoryUid, int recipeSlotStart, int recipeSlotCount, int inventorySlotStart, int inventorySlotCount) {
		ErrorUtil.checkNotNull(containerClass, "containerClass");
		ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");

		IRecipeTransferInfo<C> recipeTransferHelper = new BasicRecipeTransferInfo<>(containerClass, recipeCategoryUid, recipeSlotStart, recipeSlotCount, inventorySlotStart, inventorySlotCount);
		addRecipeTransferHandler(recipeTransferHelper);
	}

	@Override
	public <C extends Container> void addRecipeTransferHandlerWithOutput(Class<C> containerClass, String recipeCategoryUid, int recipeSlotStart, int recipeSlotCount, int inventorySlotStart, int inventorySlotCount, int outputSlot) {
		ErrorUtil.checkNotNull(containerClass, "containerClass");
		ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");

		IRecipeTransferInfo<C> recipeTransferHelper = new BasicRecipeTransferInfo<>(containerClass, recipeCategoryUid, recipeSlotStart, recipeSlotCount, inventorySlotStart, inventorySlotCount)
				.setCraftingSlot(outputSlot);
		addRecipeTransferHandler(recipeTransferHelper);
	}

	@Override
	public <C extends Container> void addRecipeTransferHandler(IRecipeTransferInfo<C> recipeTransferInfo) {
		ErrorUtil.checkNotNull(recipeTransferInfo, "recipeTransferInfo");
		if (Config.isRecipeCategoryDisabled(recipeTransferInfo.getRecipeCategoryUid())) {
			return;
		}

		IRecipeTransferHandler<C> recipeTransferHandler = new BasicRecipeTransferHandler<>(stackHelper, handlerHelper, recipeTransferInfo);
		addRecipeTransferHandler(recipeTransferHandler, recipeTransferInfo.getRecipeCategoryUid());
	}

	@Override
	public void addRecipeTransferHandler(IRecipeTransferHandler<?> recipeTransferHandler, String recipeCategoryUid) {
		ErrorUtil.checkNotNull(recipeTransferHandler, "recipeTransferHandler");
		ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
		if (Config.isRecipeCategoryDisabled(recipeCategoryUid)) {
			return;
		}

		Class<?> containerClass = recipeTransferHandler.getContainerClass();
		this.recipeTransferHandlers.put(containerClass, recipeCategoryUid, recipeTransferHandler);
	}

	@Override
	public void addUniversalRecipeTransferHandler(IRecipeTransferHandler<?> recipeTransferHandler) {
		ErrorUtil.checkNotNull(recipeTransferHandler, "recipeTransferHandler");

		Class<?> containerClass = recipeTransferHandler.getContainerClass();
		this.recipeTransferHandlers.put(containerClass, Constants.UNIVERSAL_RECIPE_TRANSFER_UID, recipeTransferHandler);
	}

	@Override
	public <C extends Container> void overrideOutputSlot(Class<C> containerClass, String recipeCategoryUid, int outputSlot) {
		ErrorUtil.checkNotNull(containerClass, "containerClass");
		ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");

		// A negative override blocks any later one
		Object2IntMap<String> overrides = outputSlotOverrides.computeIfAbsent(containerClass, k -> new Object2IntOpenHashMap<>());
		if (overrides.getInt(recipeCategoryUid) >= 0) {
			overrides.put(recipeCategoryUid, outputSlot);
		}
	}

	@SuppressWarnings("rawtypes")
	public ImmutableTable<Class, String, IRecipeTransferHandler> getRecipeTransferHandlers() {

		for (Map.Entry<Class<? extends Container>, Object2IntMap<String>> row : outputSlotOverrides.entrySet()) {
			Class<? extends Container> containerClass = row.getKey();
			for (Object2IntMap.Entry<String> entry : row.getValue().object2IntEntrySet()) {
				String recipeCategoryId = entry.getKey();
				int outputSlotOverride = entry.getIntValue();

				IRecipeTransferHandler<?> handler = recipeTransferHandlers.get(containerClass, recipeCategoryId);
				if (handler instanceof BasicRecipeTransferHandler) {
					if (outputSlotOverride < 0) {
						Log.get().info("Output slot override blocked for type '{}' and category '{}'", containerClass, recipeCategoryId);
						continue;
					}

					((BasicRecipeTransferHandler<?>) handler).overrideOutputSlot(outputSlotOverride);
				} else if (handler == null) {
					Log.get().error("Unable to override output slot for type '{}' and category '{}', because no recipe transfer handler is found", containerClass, recipeCategoryId);
				} else {
					Log.get().error("Unable to override output slot for type '{}' and category '{}', because recipe transfer handler is customized", containerClass, recipeCategoryId);
				}
			}
		}

		return recipeTransferHandlers.toImmutable();
	}
}
