package com.xfw.spellexpansion.entity.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.xfw.spellexpansion.SpellExpansion;
import com.xfw.spellexpansion.entity.VoodooPoppetEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class VoodooPoppetModel extends HumanoidModel<VoodooPoppetEntity> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(SpellExpansion.id("voodoo_poppet"), "main");
	private final ModelPart bb_main;

	public VoodooPoppetModel(ModelPart root) {
		super(root);
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		CubeDeformation deformation = new CubeDeformation(0.0F);
		MeshDefinition meshdefinition = HumanoidModel.createMesh(deformation, 0.0F);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(0, 10).addBox(-1.0F, -6.0F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(14, 10).addBox(-0.5F, -5.0F, -2.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(10, 10).addBox(-0.5F, -5.0F, 1.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(10, 16).addBox(-0.5F, -4.0F, 0.25F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(14, 16).addBox(-0.5F, -4.0F, -1.25F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(24, 24).addBox(0.0F, -8.5F, -4.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(24, 24).addBox(0.0F, -11.5F, 0.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		bb_main.addOrReplaceChild("pins_r1", CubeListBuilder.create().texOffs(0, 25).addBox(-5.0F, -5.0F, 1.0F, 4.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		bb_main.addOrReplaceChild("pins_r2", CubeListBuilder.create().texOffs(9, 24).addBox(0.4F, -8.2F, -2.5F, 0.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-4.8F, -10.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		bb_main.addOrReplaceChild("pins_r3", CubeListBuilder.create().texOffs(0, 25).addBox(-2.5F, -5.0F, 0.8F, 4.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int red) {
		bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red);
	}

	@Override
	public void setupAnim(VoodooPoppetEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
	}
}