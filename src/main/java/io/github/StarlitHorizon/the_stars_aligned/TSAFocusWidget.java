package io.github.StarlitHorizon.the_stars_aligned;


import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import static io.github.StarlitHorizon.the_stars_aligned.items.TSAItems.STAR_SWORD;


public class TSAFocusWidget extends AbstractWidget {
	private final ItemStack stack;

	public TSAFocusWidget(int x, int y, int width, int height, ItemStack stack) {
		super(x, y, width, height, Component.empty());
		this.stack = stack;
	}
	@Override
	protected void extractWidgetRenderState(GuiGraphicsExtractor graphics) {

		int col1 = 0xFF00FF00; // Green
		int col2 = 0xFF0000FF; // Blue

		if (stack.is(STAR_SWORD))
			graphics.fillGradient(getX(), getY(), getX() + this.width, getY() + this.height, col1, col1);
		else graphics.fillGradient(getX(), getY(), getX() + this.width, getY() + this.height, col2, col2);
	}
	@Override
	protected void updateWidgetNarration(NarrationElementOutput builder) {
		// For brevity, we'll just skip this for now - if you want to add narration to your widget, you can do so here.
		return;
	}
}
