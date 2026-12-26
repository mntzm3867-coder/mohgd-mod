package com.example.hasssen6;


import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;

public class LuckyBlock implements ModInitializer {

	public static final String MOD_ID = "hasssen6";

	// ---- الميزة المولدة تلقائياً ----
	// الوصف: (من خيارات v9) 
	// النمط: بلوك + التأثير: بدون

	public static final Block LUCKY_BLOCK = Registry.register(BuiltInRegistries.BLOCK,
			id("lucky_block"),
			new Block(BlockBehaviour.Properties.of().strength(1.0F, 1.0F).sound(SoundType.STONE)));
	public static final BlockItem LUCKY_BLOCK_ITEM = Registry.register(BuiltInRegistries.ITEM,
			id("lucky_block"),
			new BlockItem(LUCKY_BLOCK, new Item.Properties()));

	@Override
	public void onInitialize() {
		// إضافة العنصر/البلوك إلى تبويب الإبداع
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS)
				.register(entries -> entries.accept(LUCKY_BLOCK));
	}

	public static ResourceLocation id(String path) {
		return new ResourceLocation(MOD_ID, path);
	}
}
