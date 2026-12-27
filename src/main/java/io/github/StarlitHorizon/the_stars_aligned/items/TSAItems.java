package io.github.StarlitHorizon.the_stars_aligned.items;

import io.github.StarlitHorizon.the_stars_aligned.TheStarsAligned;
//import io.github.StarlitHorizon.the_stars_aligned.blocks.TSABlocks;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Unit;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemLore;

import java.util.List;
import java.util.function.Function;

public class TSAItems {

	public static void initialize() {
		// Register the group.
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TSA_CREATIVE_TAB_KEY, TSA_CREATIVE_TAB);
	}

	public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
		// Create the item instance.
		Item item = itemFactory.apply(settings.setId(itemKey));

		// Register the item.
		Registry.register(BuiltInRegistries.ITEM, itemKey, item);

		return item;
	}

	public static final Item STAR_SWORD = register(
		TSAItemIds.STAR_SWORD,
		Item::new,
		new Item
			.Properties()
			.fireResistant()
			.component(DataComponents.UNBREAKABLE, Unit.INSTANCE)
			.sword(ToolMaterial.NETHERITE,3,-2.3F)
	);

	public static final ResourceKey<CreativeModeTab> TSA_CREATIVE_TAB_KEY = ResourceKey.create(
		BuiltInRegistries.CREATIVE_MODE_TAB.key(), TheStarsAligned.id("tsa_creative_tab")
	);



	public static final CreativeModeTab TSA_CREATIVE_TAB = FabricCreativeModeTab.builder()
		.icon(() -> new ItemStack(TSAItems.STAR_SWORD))
		.title(Component.translatable("creativeTab.the_stars_aligned"))
		.displayItems((params, output) -> {
			output.accept(TSAItems.STAR_SWORD);
			//output.accept(TSABlocks.STELLAR_FOCUS);


			// And custom ItemStacks
			ItemStack stack = new ItemStack(Items.SEA_PICKLE);
			stack.set(DataComponents.ITEM_NAME, Component.literal("Pickle Rick"));
			stack.set(DataComponents.LORE, new ItemLore(List.of(Component.literal("I'm pickle riiick!!"))));
			output.accept(stack);
		})
		.build();
}
