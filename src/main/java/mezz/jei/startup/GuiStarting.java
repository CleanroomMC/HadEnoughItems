package mezz.jei.startup;

import mezz.jei.util.Translator;
import net.minecraft.client.gui.GuiScreen;

class GuiStarting extends GuiScreen {
	private final GuiScreen next;

	GuiStarting(GuiScreen next) {
		this.next = next;
	}

	@Override
	public void updateScreen() {
		if (!JeiStarter.isStarting()) {
			this.mc.displayGuiScreen(this.next);
		}
	}

	@Override
	public void drawScreen(int mouseX, int mouseY, float partialTicks) {
		this.drawDefaultBackground();
		this.drawCenteredString(this.fontRenderer, Translator.translateToLocal("hei.gui.starting"), this.width / 2, (this.height - this.fontRenderer.FONT_HEIGHT) / 2, 0xFFFFFF);
		super.drawScreen(mouseX, mouseY, partialTicks);
	}
}
