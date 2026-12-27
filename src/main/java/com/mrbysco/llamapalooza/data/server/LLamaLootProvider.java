package com.mrbysco.llamapalooza.data.server;

import com.mrbysco.llamapalooza.registry.LLamaRegistry;
import com.mrbysco.llamapalooza.registry.LLamaTables;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.TagEntry;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.stream.Stream;

public class LLamaLootProvider {

	public static class LLamaEntityLoot extends EntityLootSubProvider {
		public LLamaEntityLoot(Context context) {
			super(FeatureFlags.REGISTRY.allFlags(), context);
		}

		@Override
		public void generate() {
			this.add(
					LLamaRegistry.LOOT_LLAMA.get(),
					LootTable.lootTable()
							.withPool(
									LootPool.lootPool()
											.setRolls(ContextIntProviders.exactly(1))
											.add(
													LootItem.lootTableItem(Items.LEATHER)
															.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
															.apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
											)
							)
			);
		}

		@Override
		protected Stream<EntityType<?>> getKnownEntityTypes() {
			return LLamaRegistry.ENTITY_TYPES.getEntries().stream().map(DeferredHolder::get);
		}
	}

	public static class LLamaGiftLoot implements LootTableSubProvider {
		private final LootTableSubProvider.Context output;
		private final HolderGetter<Item> items;

		public LLamaGiftLoot(LootTableSubProvider.Context output) {
			this.output = output;
			this.items = output.lookup(Registries.ITEM);
		}

		@Override
		public void run() {
			this.output.accept(LLamaTables.GENERAL, LootTable.lootTable()
					.withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1))
							.name("main")
							.add(TagEntry.expandTag(items.getOrThrow(ItemTags.DIRT)).setWeight(10)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 16)))
							)
							.add(TagEntry.expandTag(items.getOrThrow(ItemTags.LOGS)).setWeight(8)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 4)))
							)
							.add(TagEntry.expandTag(items.getOrThrow(Tags.BlockItems.GRAVELS.item())).setWeight(8)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 16)))
							)
							.add(TagEntry.expandTag(items.getOrThrow(Tags.BlockItems.COBBLESTONES.item())).setWeight(8)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 16)))
							)
							.add(TagEntry.expandTag(items.getOrThrow(Tags.BlockItems.SANDS.item())).setWeight(6)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 16)))
							)
							.add(LootItem.lootTableItem(Items.CLAY).setWeight(5)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 4)))
							)
					)
			);
			this.output.accept(LLamaTables.ORES, LootTable.lootTable()
					.withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1))
							.name("main")
							.add(TagEntry.expandTag(items.getOrThrow(Tags.BlockItems.ORES_COAL.item())).setWeight(20)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 6)))
							)
							.add(TagEntry.expandTag(items.getOrThrow(Tags.BlockItems.ORES_IRON.item())).setWeight(18)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 5)))
							)
							.add(TagEntry.expandTag(items.getOrThrow(Tags.BlockItems.ORES_COPPER.item())).setWeight(15)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 5)))
							)
							.add(TagEntry.expandTag(items.getOrThrow(Tags.BlockItems.ORES_GOLD.item())).setWeight(10)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 4)))
							)
							.add(TagEntry.expandTag(items.getOrThrow(Tags.BlockItems.ORES_LAPIS.item())).setWeight(8)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3)))
							)
							.add(TagEntry.expandTag(items.getOrThrow(Tags.BlockItems.ORES_REDSTONE.item())).setWeight(8)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3)))
							)
							.add(TagEntry.expandTag(items.getOrThrow(Tags.BlockItems.ORES_QUARTZ.item())).setWeight(6)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3)))
							)
							.add(TagEntry.expandTag(items.getOrThrow(Tags.BlockItems.ORES_EMERALD.item())).setWeight(5)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)))
							)
							.add(TagEntry.expandTag(items.getOrThrow(Tags.BlockItems.ORES_DIAMOND.item())).setWeight(4)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)))
							)
					)
			);
		}
	}
}
