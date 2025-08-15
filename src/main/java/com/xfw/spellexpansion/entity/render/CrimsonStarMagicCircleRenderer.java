package com.xfw.spellexpansion.entity.render;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.xfw.spellexpansion.SpellExpansion;
import com.xfw.spellexpansion.entity.CrimsonStarMagicCircleEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class CrimsonStarMagicCircleRenderer extends EntityRenderer<CrimsonStarMagicCircleEntity> {
    // 分开定义法阵和火焰的纹理
    public static final ResourceLocation SIGIL_TEXTURE = ResourceLocation.fromNamespaceAndPath(SpellExpansion.MODID, "textures/entity/sigil.png");
    public static final ResourceLocation FLAME_TEXTURE = ResourceLocation.fromNamespaceAndPath(SpellExpansion.MODID, "textures/entity/flame.png");

    public CrimsonStarMagicCircleRenderer(EntityRendererProvider.Context mgr) {
        super(mgr);
    }

    @Override
    public ResourceLocation getTextureLocation(CrimsonStarMagicCircleEntity entity) {
        return SIGIL_TEXTURE;
    }

    @Override
    public void render(CrimsonStarMagicCircleEntity flameStrike, float entityYaw, float delta, PoseStack matrixStackIn, MultiBufferSource bufferIn, int packedLightIn) {
        matrixStackIn.pushPose();
        float rotationFactor = (float) flameStrike.tickCount + delta;
        float radius = flameStrike.getRadius();
        // 渲染原始法阵
        renderSigil(flameStrike,matrixStackIn, bufferIn, radius, rotationFactor, packedLightIn,0.15f);
        renderFlame(flameStrike,matrixStackIn, bufferIn, radius * 1.08F, rotationFactor, packedLightIn, 0.001f, 0.5f);
        renderFlame(flameStrike,matrixStackIn, bufferIn, radius, rotationFactor, packedLightIn, 0.05f, 0.3f);

        // 在实体上方20格处渲染相反法阵
        matrixStackIn.pushPose();
        matrixStackIn.translate(0.0D, 20.0D, 0.0D); // 上移20格
        matrixStackIn.mulPose(Axis.ZP.rotationDegrees(180));
        renderSigil(flameStrike, matrixStackIn, bufferIn, radius, rotationFactor, packedLightIn, 0.15f);
        renderFlame(flameStrike, matrixStackIn, bufferIn, radius * 1.08F, rotationFactor, packedLightIn, 0.001f, 0.5f);
        renderFlame(flameStrike, matrixStackIn, bufferIn, radius, rotationFactor, packedLightIn, 0.05f, 0.3f);
        matrixStackIn.popPose();

        matrixStackIn.popPose();
        super.render(flameStrike, entityYaw, delta, matrixStackIn, bufferIn, packedLightIn);
    }

    // 渲染法阵部分（sigil）
    private void renderSigil(CrimsonStarMagicCircleEntity flameStrike, PoseStack matrixStack, MultiBufferSource buffer, float radius, float rotationFactor, int packedLight, float heightOffset) {
        matrixStack.pushPose();
        matrixStack.translate(0.0D, heightOffset, 0.0D);
        // 应用旋转和缩放
        matrixStack.scale(radius, radius, radius);
        matrixStack.mulPose(Axis.YP.rotationDegrees(90.0F - flameStrike.getYRot() + rotationFactor/10));
        VertexConsumer sigilBuilder = buffer.getBuffer(RenderType.entityCutout(SIGIL_TEXTURE));
        renderQuad(matrixStack.last(), sigilBuilder, packedLight,1);

        matrixStack.popPose();
    }

    // 渲染火焰部分（flame）- 使用叠加透明
    private void renderFlame(CrimsonStarMagicCircleEntity flameStrike, PoseStack matrixStack, MultiBufferSource buffer, float radius, float rotationFactor, int packedLight, float heightOffset, float alpha) {
        matrixStack.pushPose();
        matrixStack.translate(0.0D, heightOffset, 0.0D);
        // 应用旋转和缩放
        matrixStack.scale(radius, radius, radius);
        matrixStack.mulPose(Axis.YP.rotationDegrees(90.0F - flameStrike.getYRot() + rotationFactor/10));
        // 使用叠加透明（additive transparency）渲染火焰
        VertexConsumer flameBuilder = buffer.getBuffer(RenderType.energySwirl(FLAME_TEXTURE, 0, 0));
        renderQuad(matrixStack.last(), flameBuilder, packedLight , alpha);

        matrixStack.popPose();
    }

    private void renderQuad(PoseStack.Pose pose, VertexConsumer builder, int packedLight, float alpha) {
        int alphaInt = (int)(alpha * 255);
        builder.addVertex(pose, -1, 0, -1).setColor(255, 255, 255, alphaInt).setUv(0, 0).setOverlay(OverlayTexture.NO_OVERLAY).setLight(packedLight).setNormal(pose, 0, 1, 0);
        builder.addVertex(pose, -1, 0, 1).setColor(255, 255, 255, alphaInt).setUv(0, 1).setOverlay(OverlayTexture.NO_OVERLAY).setLight(packedLight).setNormal(pose, 0, 1, 0);
        builder.addVertex(pose, 1, 0, 1).setColor(255, 255, 255, alphaInt).setUv(1, 1).setOverlay(OverlayTexture.NO_OVERLAY).setLight(packedLight).setNormal(pose, 0, 1, 0);
        builder.addVertex(pose, 1, 0, -1).setColor(255, 255, 255, alphaInt).setUv(1, 0).setOverlay(OverlayTexture.NO_OVERLAY).setLight(packedLight).setNormal(pose, 0, 1, 0);
    }
}
