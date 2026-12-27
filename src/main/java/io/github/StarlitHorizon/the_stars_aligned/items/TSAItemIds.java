package io.github.StarlitHorizon.the_stars_aligned.items;

import io.github.StarlitHorizon.the_stars_aligned.TheStarsAligned;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class TSAItemIds {
	public static ResourceKey<Item> create(String name) {
		// Create the item key.
		return ResourceKey.create(Registries.ITEM, TheStarsAligned.id(name));
	}

	public static final ResourceKey<Item> STAR_SWORD = create("star_sword");
	//public static final ResourceKey<Item> STELLAR_FOCUS = create("stellar_focus");

}
