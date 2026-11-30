package mezz.jei.gui.ingredients;

import javax.annotation.Nullable;
import java.awt.Color;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;

import mezz.jei.Internal;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.gui.IGuiIngredient;
import mezz.jei.api.gui.ITooltipCallback;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.config.Config;
import mezz.jei.gui.TooltipRenderer;
import mezz.jei.ingredients.IngredientFilter;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.startup.ForgeModIdHelper;
import mezz.jei.util.ErrorUtil;
import mezz.jei.util.Log;
import mezz.jei.util.Translator;

public class GuiIngredient<T> extends Gui implements IGuiIngredient<T> {
	private static final String oreDictionaryIngredient = Translator.translateToLocal("jei.tooltip.recipe.ore.dict");

	private final int slotIndex;
	private final boolean input;

	private final Rectangle rect;
	private final int xPadding;
	private final int yPadding;

	private final CycleTimer cycleTimer;
	final List<T> displayIngredients = new ArrayList<>(); // ingredients, taking focus into account
	private final List<T> allIngredients = new ArrayList<>(); // all ingredients, ignoring focus
    /**
     * For {@link #getDisplayedIngredient()}. Not stored in {@link #displayIngredients} because it's
     * reserved for tooltip rendering.
     */
    @Nullable
    private T focusedMatch;
	final IIngredientRenderer<T> ingredientRenderer;
	final IIngredientHelper<T> ingredientHelper;
	private List<ITooltipCallback<T>> tooltipCallbacks = Collections.emptyList();
	@Nullable
	private IDrawable background;
	@Nullable
	private IngredientListPreview ingredientPreview;
	private boolean ingredientPreviewInvalidated = true;

	private boolean enabled;

	public GuiIngredient(
		int slotIndex,
		boolean input,
		IIngredientRenderer<T> ingredientRenderer,
		IIngredientHelper<T> ingredientHelper,
		Rectangle rect,
		int xPadding, int yPadding,
		int cycleOffset
	) {
		this.ingredientRenderer = ingredientRenderer;
		this.ingredientHelper = ingredientHelper;

		this.slotIndex = slotIndex;
		this.input = input;

		this.rect = rect;
		this.xPadding = xPadding;
		this.yPadding = yPadding;

		this.cycleTimer = new CycleTimer(cycleOffset);
	}

	public Rectangle getRect() {
		return rect;
	}

	public int getXPadding() {
		return xPadding;
	}

	public int getYPadding() {
		return yPadding;
	}

	public boolean isMouseOver(int xOffset, int yOffset, int mouseX, int mouseY) {
		return enabled && (mouseX >= xOffset + rect.x) && (mouseY >= yOffset + rect.y) && (mouseX < xOffset + rect.x + rect.width) && (mouseY < yOffset + rect.y + rect.height);
	}

	@Nullable
	@Override
	public T getDisplayedIngredient() {
		if (focusedMatch != null) {
			return focusedMatch;
		}
		return cycleTimer.getCycledItem(displayIngredients);
	}

	@Override
	public List<T> getAllIngredients() {
		return allIngredients;
	}

	public void set(@Nullable List<T> ingredients, @Nullable IFocus<T> focus) {
		this.displayIngredients.clear();
		this.allIngredients.clear();
		List<T> displayIngredients;
		if (ingredients == null) {
			displayIngredients = Collections.emptyList();
		} else {
			displayIngredients = this.ingredientHelper.expandSubtypes(ingredients);
		}

		this.focusedMatch = getMatch(displayIngredients, focus);
		if (!Config.isRecipeIngredientPreviewEnabled() && focusedMatch != null) {
			this.displayIngredients.add(focusedMatch);
		} else {
			this.displayIngredients.addAll(filterOutHidden(displayIngredients));
		}

		if (ingredients != null) {
			this.allIngredients.addAll(ingredients);
		}
		enabled = !this.displayIngredients.isEmpty();

		// The preview is built lazily on first hover: only one slot is ever hovered at a time, so
		// wrapping every ingredient of every slot up front would be wasted work.
		this.ingredientPreview = null;
		this.ingredientPreviewInvalidated = true;
	}

	/**
	 * Every ingredient this slot accepts, as a tooltip grid, or null when there is nothing to show.
	 * Built on first request and cached until the slot is set again.
	 */
	@Nullable
	public IngredientListPreview getIngredientPreview() {
		if (ingredientPreviewInvalidated) {
			ingredientPreviewInvalidated = false;
			ingredientPreview = Config.isRecipeIngredientPreviewEnabled()
				? IngredientListPreview.create(this)
				: null;
		}
		return ingredientPreview;
	}

	private List<T> filterOutHidden(List<T> ingredients) {
		if (ingredients.isEmpty()) {
			return ingredients;
		}
		IngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
		IngredientFilter ingredientFilter = Internal.getIngredientFilter();
		List<T> visible = new ArrayList<>();
		for (T ingredient : ingredients) {
			if (ingredient == null || ingredientRegistry.isIngredientVisible(ingredient, ingredientFilter)) {
				visible.add(ingredient);
			}
		}
		if (!visible.isEmpty()) {
			return visible;
		}
		return ingredients;
	}

	public void setBackground(IDrawable background) {
		this.background = background;
	}

	@Nullable
	private T getMatch(Collection<T> ingredients, @Nullable IFocus<T> focus) {
		if (focus != null && isMode(focus.getMode())) {
			T focusValue = focus.getValue();
			return ingredientHelper.getMatch(ingredients, focusValue);
		}
		return null;
	}

	public void setTooltipCallbacks(List<ITooltipCallback<T>> tooltipCallbacks) {
		this.tooltipCallbacks = tooltipCallbacks;
	}

	@Deprecated
	public void setTooltipCallback(@Nullable ITooltipCallback<T> tooltipCallback) {
		setTooltipCallbacks(tooltipCallback == null ? Collections.emptyList() : Collections.singletonList(tooltipCallback));
	}

	/**
	 * Runs this slot's tooltip callbacks for one of its ingredients, which may be an alternative
	 * other than the displayed one.
	 */
	@SuppressWarnings("unchecked")
	public void applyTooltipCallbacks(Object ingredient, List<String> tooltip) {
		for (ITooltipCallback<T> tooltipCallback : this.tooltipCallbacks) {
			tooltipCallback.onTooltip(slotIndex, input, (T) ingredient, tooltip);
		}
	}

	public void draw(Minecraft minecraft, int xOffset, int yOffset) {
		cycleTimer.onDraw();

		if (background != null) {
			background.draw(minecraft, xOffset + rect.x, yOffset + rect.y);
		}

		T value = getDisplayedIngredient();
		try {
			ingredientRenderer.render(minecraft, xOffset + rect.x + xPadding, yOffset + rect.y + yPadding, value);
		} catch (RuntimeException | LinkageError e) {
			if (value != null) {
				throw ErrorUtil.createRenderIngredientException(e, value);
			}
			throw e;
		}

		if (displayIngredients.size() > 1 && Config.isRecipeIngredientPreviewEnabled()) {
			GlStateManager.enableAlpha();
			GlStateManager.disableDepth();
			Internal.getHelpers().getGuiHelper().getRecipeTransfer().draw(
				minecraft,
				xOffset + rect.x + rect.width - 8, // right
				yOffset + rect.y + yPadding // top
			);
			GlStateManager.enableDepth();
			GlStateManager.disableAlpha();
		}
	}

	@Override
	public void drawHighlight(Minecraft minecraft, Color color, int xOffset, int yOffset) {
		int x = rect.x + xOffset + xPadding;
		int y = rect.y + yOffset + yPadding;
		GlStateManager.disableLighting();
		GlStateManager.disableDepth();
		drawRect(x, y, x + rect.width - xPadding * 2, y + rect.height - yPadding * 2, color.getRGB());
		GlStateManager.color(1f, 1f, 1f, 1f);
	}

	public void drawOverlays(Minecraft minecraft, int xOffset, int yOffset, int mouseX, int mouseY) {
		T value = getDisplayedIngredient();
		if (value != null) {
			drawTooltip(minecraft, xOffset, yOffset, mouseX, mouseY, value);
		}
	}

	private void drawTooltip(Minecraft minecraft, int xOffset, int yOffset, int mouseX, int mouseY, T value) {
		try {
			GlStateManager.disableDepth();

			RenderHelper.disableStandardItemLighting();
			drawRect(xOffset + rect.x + xPadding,
				yOffset + rect.y + yPadding,
				xOffset + rect.x + rect.width - xPadding,
				yOffset + rect.y + rect.height - yPadding,
				0x7FFFFFFF);
			GlStateManager.color(1f, 1f, 1f, 1f);

			ITooltipFlag.TooltipFlags tooltipFlag = minecraft.gameSettings.advancedItemTooltips ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL;
			List<String> tooltip = ingredientRenderer.getTooltip(minecraft, value, tooltipFlag);
			tooltip = ForgeModIdHelper.getInstance().addModNameToIngredientTooltip(tooltip, value, ingredientHelper);

			applyTooltipCallbacks(value, tooltip);

			FontRenderer fontRenderer = ingredientRenderer.getFontRenderer(minecraft, value);
			ItemStack tooltipStack = ItemStack.EMPTY;
			if (value instanceof ItemStack) {
				tooltipStack = (ItemStack) value;
				//noinspection unchecked
				Collection<ItemStack> itemStacks = (Collection<ItemStack>) this.allIngredients;
				String oreDictEquivalent = Internal.getStackHelper().getOreDictEquivalent(itemStacks);
				if (oreDictEquivalent != null) {
					final String acceptsAny = String.format(oreDictionaryIngredient, oreDictEquivalent);
					tooltip.add(TextFormatting.GRAY + acceptsAny);
				}
			}

			int tooltipX = xOffset + mouseX;
			int tooltipY = yOffset + mouseY;
			IngredientListPreview preview = getIngredientPreview();
			if (preview != null && !GuiScreen.isShiftKeyDown()) {
				// Shift pins the tooltip, so the hint only makes sense while it is not held.
				tooltip.add(Translator.translateToLocal("hei.tooltip.recipe.ingredient_pin"));
			}
			if (preview == null) {
				TooltipRenderer.drawHoveringText(value, tooltipStack, minecraft, tooltip, tooltipX, tooltipY, fontRenderer);
			} else {
				TooltipRenderer.drawHoveringTextAndItems(
					tooltipStack,
					minecraft,
					tooltip,
					Collections.singletonList(preview.getRenderer()),
					tooltipX,
					tooltipY,
					-1,
					fontRenderer,
					getPostLayoutHook(minecraft, preview)
				);
			}

			GlStateManager.enableDepth();
		} catch (RuntimeException | LinkageError e) {
			Log.get().error("Exception when rendering tooltip on {}.", value, e);
		}
	}

	private static Consumer<Rectangle> getPostLayoutHook(Minecraft minecraft, IngredientListPreview preview) {
		if (GuiScreen.isShiftKeyDown()) {
			return bound -> {
				preview.setTooltipBounds(bound);

				GlStateManager.enableAlpha();
				int padding = 6; // 4 from tooltip itself, 2 for visible border
				Internal.getHelpers().getGuiHelper().getRecipeBackground().draw(
					minecraft,
					bound.x - padding,
					bound.y - padding,
					bound.width + padding * 2,
					bound.height + padding * 2
				);
				GlStateManager.disableAlpha();
			};
		} else {
			return preview::setTooltipBounds;
		}
	}

	@Override
	public boolean isInput() {
		return input;
	}

	public boolean isMode(IFocus.Mode mode) {
		return (input && mode == IFocus.Mode.INPUT) || (!input && mode == IFocus.Mode.OUTPUT);
	}
}
