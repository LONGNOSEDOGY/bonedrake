package net.zywiolak.bonedrake;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.entity.EntityType;
import net.zywiolak.bonedrake.client.model.BoneDrakeModel;
import net.zywiolak.bonedrake.client.renderer.BoneDrakeRenderer;

public class BoneDrakeClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(BoneDrakeModel.MODEL_LAYER, BoneDrakeModel::getTexturedModelData);
        EntityRendererRegistry.register(EntityType.ENDER_DRAGON, BoneDrakeRenderer::new);
    }
}
