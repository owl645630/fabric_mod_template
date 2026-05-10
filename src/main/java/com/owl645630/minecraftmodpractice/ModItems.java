package com.owl645630.minecraftmodpractice;

import java.util.function.Function;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ToolMaterial;

public final class ModItems {
	private static final TagKey<Item> SKYSTEEL_REPAIR_ITEMS = TagKey.create(
		Registries.ITEM,
		Identifier.fromNamespaceAndPath(MinecraftModPractice.MOD_ID, "repairs_skysteel_tool_material")
	);

	public static final ToolMaterial SKYSTEEL_TOOL_MATERIAL = new ToolMaterial(
		BlockTags.INCORRECT_FOR_IRON_TOOL,
		900,
		7.5F,
		2.5F,
		24,
		SKYSTEEL_REPAIR_ITEMS
	);

	public static final Item SKYSTEEL_SWORD = registerItem(
		"skysteel_sword",
		properties -> new Item(properties.sword(SKYSTEEL_TOOL_MATERIAL, 3.0F, -2.2F))
	);

	private ModItems() {
	}

	public static void registerModItems() {
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries ->
			entries.addAfter(Items.DIAMOND_SWORD, SKYSTEEL_SWORD)
		);
	}

	private static Item registerItem(String name, Function<Item.Properties, Item> itemFactory) {
		Identifier itemId = Identifier.fromNamespaceAndPath(MinecraftModPractice.MOD_ID, name);
		ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, itemId);
		Item item = itemFactory.apply(new Item.Properties().setId(itemKey));

		return Registry.register(
			BuiltInRegistries.ITEM,
			itemKey,
			item
		);
	}
}
