package com.xfw.spellexpansion.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.xfw.spellexpansion.SpellExpansion;
import com.xfw.spellexpansion.entity.VoodooPoppetEntity;
import com.xfw.spellexpansion.entity.model.VoodooPoppetModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;


public class VoodooPoppetRenderer extends MobRenderer<VoodooPoppetEntity, VoodooPoppetModel> {
    public VoodooPoppetRenderer(EntityRendererProvider.Context context) {
        super(context, new VoodooPoppetModel(context.bakeLayer(VoodooPoppetModel.LAYER_LOCATION)), 0.15F);
    }

    @Override
    public void render(VoodooPoppetEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        poseStack.scale(1F, 1F, 1F);
        poseStack.translate(0, -1.5F, 0);
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);

        poseStack.popPose();
    }
    @Override
    public ResourceLocation getTextureLocation(VoodooPoppetEntity entity) {
        return SpellExpansion.id("textures/entity/voodoo_poppet.png");
    }
}