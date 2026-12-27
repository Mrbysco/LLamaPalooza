package com.mrbysco.llamapalooza.client;

import com.mrbysco.llamapalooza.LlamaPalooza;
import com.mrbysco.llamapalooza.client.renderer.LlamaItemSpitRenderer;
import com.mrbysco.llamapalooza.client.renderer.LootLLamaRenderer;
import com.mrbysco.llamapalooza.registry.LLamaRegistry;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

@Mod(value = LlamaPalooza.MOD_ID, dist = Dist.CLIENT)
public class LLamaPaloozaClient {
	private static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERS = DependentDeferredRegister.createEntityRenderers(LlamaPalooza.MOD_ID);

	public void LLamaPaloozaClient(IEventBus eventBus) {
		LLamaPaloozaClient.ENTITY_RENDERS.register(eventBus);
	}

	public static DeferredHolder<?, ?> LOOT_LLAMA = ENTITY_RENDERS.registerRenderer(LLamaRegistry.LOOT_LLAMA, LootLLamaRenderer::new);
	public static DeferredHolder<?, ?> ITEM_SPIT = ENTITY_RENDERS.registerRenderer(LLamaRegistry.ITEM_SPIT, LlamaItemSpitRenderer::new);
}
