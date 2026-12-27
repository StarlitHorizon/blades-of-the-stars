package io.github.StarlitHorizon.the_stars_aligned.items;

import io.github.StarlitHorizon.the_stars_aligned.TheStarsAligned;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import java.util.concurrent.CompletableFuture;

public class ItemTagProvider extends FabricTagsProvider.ItemTagsProvider {

	public static final TagKey<Item> STELLAR_ITEMS = TagKey.create(Registries.ITEM, TheStarsAligned.id("stellar_items"));

	public ItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	protected void addTags(HolderLookup.Provider wrapperLookup) {
		//builder(STELLAR_ITEMS)
		//	.add(TSAItemIds.STAR_SWORD);
		//builder(ItemTags.SWORDS)
		//	.add(TSAItemIds.STAR_SWORD);
	}
}
