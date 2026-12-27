package com.mrbysco.llamapalooza.data;

import com.mrbysco.llamapalooza.data.client.LLamaLanguageProvider;
import com.mrbysco.llamapalooza.data.client.LlamaModelProvider;
import com.mrbysco.llamapalooza.data.server.LLamaLootProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber
public class LLamaDatagen {
	@SubscribeEvent
	static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
		event.lootTable(
				new LootTableProvider.SubProviderEntry(LLamaLootProvider.LLamaGiftLoot::new, LootContextParamSets.GIFT),
				new LootTableProvider.SubProviderEntry(LLamaLootProvider.LLamaEntityLoot::new, LootContextParamSets.ENTITY)
		);
	}

	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		event.createProvider(LLamaLanguageProvider::new);
		event.createProvider(LlamaModelProvider::new);
	}
}
