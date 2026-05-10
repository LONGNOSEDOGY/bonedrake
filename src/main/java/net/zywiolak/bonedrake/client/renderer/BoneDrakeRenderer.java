package net.zywiolak.bonedrake.client.renderer;

import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.util.Identifier;
import net.zywiolak.bonedrake.client.model.BoneDrakeModel;

/**
 * Texture file must be at:
 * src/main/resources/assets/bonedrake/textures/entity/bonedrake.png
 */
public class BoneDrakeRenderer extends EntityRenderer<EnderDragonEntity> {

    private static final Identifier TEXTURE =
            Identifier.of("bonedrake", "textures/entity/bonedrake.png");

    private final BoneDrakeModel model;

    public BoneDrakeRenderer(EntityRendererFactory.Context context) {
        super(context);
        this.model = new BoneDrakeModel(context.getPart(BoneDrakeModel.MODEL_LAYER));
    }

    @Override
    public void render(EnderDragonEntity entity, float yaw, float tickDelta,
                       MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        matrices.push();
        this.model.setAngles(entity, 0f, 0f, entity.age + tickDelta, yaw, 0f);
        this.model.render(matrices,
                vertexConsumers.getBuffer(RenderLayer.getEntityCutoutNoCull(TEXTURE)),
                light, OverlayTexture.DEFAULT_UV, 0xFFFFFFFF);
        matrices.pop();
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }

    @Override
    public Identifier getTexture(EnderDragonEntity entity) {
        return TEXTURE;
    }
}
