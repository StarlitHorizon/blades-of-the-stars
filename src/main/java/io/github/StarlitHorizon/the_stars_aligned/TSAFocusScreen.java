package io.github.StarlitHorizon.the_stars_aligned;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public class TSAFocusScreen extends Screen {
	private ItemStack stack;
	public TSAFocusScreen(Component title, ItemStack stack) {
		super(title);
		this.stack = stack;
	}
	@Override
	protected void init() {
		TSAFocusWidget tsaFocusWidget = new TSAFocusWidget(40, 80, 120, 20, stack);
		this.addRenderableWidget(tsaFocusWidget);
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics) {
		super.extractRenderState(graphics);
	}
}
