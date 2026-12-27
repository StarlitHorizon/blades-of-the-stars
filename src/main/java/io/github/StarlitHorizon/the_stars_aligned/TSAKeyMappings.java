package io.github.StarlitHorizon.the_stars_aligned;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public class TSAKeyMappings implements ClientModInitializer {
	KeyMapping.Category CATEGORY = KeyMapping.Category.register(
		TheStarsAligned.id("tsa_keybinds")
	);
	KeyMapping openStellarFocusKey = KeyMappingHelper.registerKeyMapping(
		new KeyMapping(
			"key.the_stars_aligned.open_focus", // The translation key for the key mapping.
			InputConstants.Type.KEYBOARD, // The type of the keybinding.
			InputConstants.KEY_H, // The keycode of the key.
			this.CATEGORY // The category of the mapping.
		));

	@Override
	public void onInitializeClient() {
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (this.openStellarFocusKey.consumeClick()) {
				if (client.player == null) return;

				Minecraft.getInstance().gui.setScreen(
					new TSAFocusScreen(Component.empty(), client.player.getWeaponItem())
				);;
			}
		});
	}
}
