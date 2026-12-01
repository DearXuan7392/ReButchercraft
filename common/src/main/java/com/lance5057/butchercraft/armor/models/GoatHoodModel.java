package com.lance5057.butchercraft.armor.models;

import com.lance5057.butchercraft.Butchercraft;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;

// Made with Blockbench 4.8.3
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class GoatHoodModel extends HumanoidModel<HumanoidRenderState> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			Identifier.fromNamespaceAndPath(Butchercraft.MOD_ID, "goat_hood"), "main");

	public GoatHoodModel(ModelPart root) {
		super(root);
	}

	public static MeshDefinition createLayer(CubeDeformation deformation) {
		MeshDefinition meshdefinition = HumanoidModel.createMesh(deformation, 0.5f);
		PartDefinition partdefinition = meshdefinition.getRoot();

		// 26.1 中 copyModelProperties 会复制 vanilla 盔甲模型全 true 的可见性, 非本槽位的部位必须清空盒体
		partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
		partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.ZERO);
		partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.ZERO);
		partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.ZERO);
		partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.ZERO);
		// 26.1 移植注释: 部位 pose 必须与 vanilla 一致(渲染提交时 resetPose 会重置回 PartPose 声明值, 不再被 copyModelProperties 的位置覆盖兜底)
		PartDefinition Head2 = partdefinition.addOrReplaceChild("head",
				CubeListBuilder.create().texOffs(12, 55)
						.addBox(-2.49F, -13, -6F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(12, 55)
						.addBox(0.49F, -13, -6F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(2, 61).mirror()
						.addBox(2.5F, -9, -6F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(2, 61)
						.addBox(-5.5F, -9, -6F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(23, 52)
						.addBox(0.0F, 0F, -10F, 0.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		// head 替换时 vanilla hat 已转移到 head 下(UV(32,0) 在 64x64 纹理界内, 1.21.1 时同样渲染), 保留

		Head2.addOrReplaceChild("HeadMain", CubeListBuilder.create().texOffs(34, 46).addBox(-3.5F, -6.5416F, 6.0904F,
				5.0F, 7.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.0F, 7F, -10F, 0.9599F, 0.0F, 0.0F));

		return meshdefinition;
	}
}