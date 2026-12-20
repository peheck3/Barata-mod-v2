package com.baratas.client;

import com.baratas.BaratasMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.util.Identifier;

public class BaratasClient implements ClientModInitializer {

    private static final Identifier TEX_COMMON = new Identifier(BaratasMod.MOD_ID, "textures/entity/cockroach.png");
    private static final Identifier TEX_GIANT = new Identifier(BaratasMod.MOD_ID, "textures/entity/giant_cockroach.png");
    private static final Identifier TEX_FLYING = new Identifier(BaratasMod.MOD_ID, "textures/entity/flying_cockroach.png");
    private static final Identifier TEX_JUMPING = new Identifier(BaratasMod.MOD_ID, "textures/entity/jumping_cockroach.png");

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(
                RealisticCockroachModel.LAYER_LOCATION,
                RealisticCockroachModel::getTexturedModelData
        );

        EntityRendererRegistry.register(BaratasMod.COCKROACH,
                ctx -> new CockroachRenderer<>(ctx, TEX_COMMON, 0.85f));

        EntityRendererRegistry.register(BaratasMod.GIANT_COCKROACH,
                ctx -> new CockroachRenderer<>(ctx, TEX_GIANT, 2.35f));

        EntityRendererRegistry.register(BaratasMod.FLYING_COCKROACH,
                ctx -> new CockroachRenderer<>(ctx, TEX_FLYING, 1.25f));

        EntityRendererRegistry.register(BaratasMod.JUMPING_COCKROACH,
                ctx -> new CockroachRenderer<>(ctx, TEX_JUMPING, 1.1f));
    }
}
