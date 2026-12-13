package net.enderboy500.netherandend.client;

import net.enderboy500.netherandend.content.NetherAndEndEntities;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;

public class NetherAndEndCommonClient {
    public static void init() {
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, NetherAndEndEntities.DRAGON_CHARGE.get(), ThrownItemRenderer::new);
    }
}
