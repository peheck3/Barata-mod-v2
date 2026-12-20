package com.baratas.client;

import com.baratas.entity.CockroachEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class CockroachRenderer<T extends CockroachEntity> extends MobEntityRenderer<T, RealisticCockroachModel<T>> {

    private final Identifier texture;
    private final float renderScale;

    public CockroachRenderer(EntityRendererFactory.Context context, Identifier texture, float renderScale) {
        super(context, new RealisticCockroachModel<>(context.getPart(RealisticCockroachModel.LAYER_LOCATION)), 0.35f * renderScale);
        this.texture = texture;
        this.renderScale = renderScale;
    }

    @Override
    protected void scale(T entity, MatrixStack matrices, float amount) {
        matrices.scale(this.renderScale, this.renderScale, this.renderScale);
        super.scale(entity, matrices, amount);
    }

    @Override
    public Identifier getTexture(T entity) {
        return this.texture;
    }
}
