package com.lance5057.butchercraft;

import com.lance5057.butchercraft.armor.models.ApronModel;
import com.lance5057.butchercraft.armor.models.BootsModel;
import com.lance5057.butchercraft.armor.models.BunnyEarsModel;
import com.lance5057.butchercraft.armor.models.BunnyTailModel;
import com.lance5057.butchercraft.armor.models.ChickenMaskModel;
import com.lance5057.butchercraft.armor.models.CowHoodModel;
import com.lance5057.butchercraft.armor.models.GlovesModel;
import com.lance5057.butchercraft.armor.models.GoatHoodModel;
import com.lance5057.butchercraft.armor.models.MaskModel;
import com.lance5057.butchercraft.armor.models.PaperHatModel;
import com.lance5057.butchercraft.armor.models.PigHoodModel;
import com.lance5057.butchercraft.armor.models.SheepHoodModel;
import com.lance5057.butchercraft.client.ArmPoses;
import com.lance5057.butchercraft.client.block_models.CowHeadModel;
import com.lance5057.butchercraft.client.block_models.ChickenHeadModel;
import com.lance5057.butchercraft.client.block_models.SheepHeadModel;
import com.lance5057.butchercraft.client.block_models.PigHeadModel;
import com.lance5057.butchercraft.client.block_models.GoatHeadModel;
import com.lance5057.butchercraft.client.block_models.RabbitHeadModel;
import com.lance5057.butchercraft.client.block_models.CowSkullHeadModel;
import com.lance5057.butchercraft.client.block_models.SheepSkullHeadModel;
import com.lance5057.butchercraft.client.block_models.PigSkullHeadModel;
import com.lance5057.butchercraft.client.block_models.ChickenSkullHeadModel;
import com.lance5057.butchercraft.client.block_models.GoatSkullHeadModel;
import com.lance5057.butchercraft.client.block_models.RabbitSkullHeadModel;

import com.lance5057.butchercraft.client.rendering.RenderUtil;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.LayerDefinitions;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector4f;

// 26.1: EventBusSubscriber 不再区分 bus; 盔甲模型走 Model 接口; 渲染 fog API 改为 FogData
@EventBusSubscriber(modid = Butchercraft.MOD_ID, value = Dist.CLIENT)
public class ButchercraftModClientEvents {

	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(PaperHatModel.LAYER_LOCATION, () -> LayerDefinition
				.create(PaperHatModel.createLayer(LayerDefinitions.INNER_ARMOR_DEFORMATION), 32, 32));
		event.registerLayerDefinition(ApronModel.LAYER_LOCATION,
				() -> LayerDefinition.create(ApronModel.createLayer(LayerDefinitions.OUTER_ARMOR_DEFORMATION), 32, 32));
		event.registerLayerDefinition(GlovesModel.LAYER_LOCATION, () -> LayerDefinition
				.create(GlovesModel.createLayer(LayerDefinitions.OUTER_ARMOR_DEFORMATION), 32, 32));
		event.registerLayerDefinition(BootsModel.LAYER_LOCATION,
				() -> LayerDefinition.create(BootsModel.createLayer(LayerDefinitions.OUTER_ARMOR_DEFORMATION), 32, 32));
		event.registerLayerDefinition(MaskModel.LAYER_LOCATION,
				() -> LayerDefinition.create(MaskModel.createLayer(LayerDefinitions.OUTER_ARMOR_DEFORMATION), 32, 32));
		event.registerLayerDefinition(BunnyEarsModel.LAYER_LOCATION, () -> LayerDefinition
				.create(BunnyEarsModel.createLayer(LayerDefinitions.INNER_ARMOR_DEFORMATION), 16, 16));
		event.registerLayerDefinition(BunnyTailModel.LAYER_LOCATION, () -> LayerDefinition
				.create(BunnyTailModel.createLayer(LayerDefinitions.INNER_ARMOR_DEFORMATION), 16, 16));
		event.registerLayerDefinition(PigHoodModel.LAYER_LOCATION, () -> LayerDefinition
				.create(PigHoodModel.createLayer(LayerDefinitions.OUTER_ARMOR_DEFORMATION), 64, 64));
		event.registerLayerDefinition(GoatHoodModel.LAYER_LOCATION, () -> LayerDefinition
				.create(GoatHoodModel.createLayer(LayerDefinitions.OUTER_ARMOR_DEFORMATION), 64, 64));
		event.registerLayerDefinition(CowHoodModel.LAYER_LOCATION, () -> LayerDefinition
				.create(CowHoodModel.createLayer(LayerDefinitions.OUTER_ARMOR_DEFORMATION), 64, 64));
		event.registerLayerDefinition(SheepHoodModel.LAYER_LOCATION, () -> LayerDefinition
				.create(SheepHoodModel.createLayer(LayerDefinitions.OUTER_ARMOR_DEFORMATION), 64, 64));
		event.registerLayerDefinition(ChickenMaskModel.LAYER_LOCATION, () -> LayerDefinition
				.create(ChickenMaskModel.createLayer(LayerDefinitions.OUTER_ARMOR_DEFORMATION), 64, 32));

		event.registerLayerDefinition(CowHeadModel.LAYER_LOCATION, () -> CowHeadModel.createBodyLayer());
		event.registerLayerDefinition(ChickenHeadModel.LAYER_LOCATION, () -> ChickenHeadModel.createBodyLayer());
		event.registerLayerDefinition(SheepHeadModel.LAYER_LOCATION, () -> SheepHeadModel.createBodyLayer());
		event.registerLayerDefinition(PigHeadModel.LAYER_LOCATION, () -> PigHeadModel.createBodyLayer());
		event.registerLayerDefinition(GoatHeadModel.LAYER_LOCATION, () -> GoatHeadModel.createBodyLayer());
		event.registerLayerDefinition(RabbitHeadModel.LAYER_LOCATION, () -> RabbitHeadModel.createBodyLayer());

		event.registerLayerDefinition(CowSkullHeadModel.LAYER_LOCATION, () -> CowSkullHeadModel.createBodyLayer());
		event.registerLayerDefinition(SheepSkullHeadModel.LAYER_LOCATION, () -> SheepSkullHeadModel.createBodyLayer());
		event.registerLayerDefinition(PigSkullHeadModel.LAYER_LOCATION, () -> PigSkullHeadModel.createBodyLayer());
		event.registerLayerDefinition(ChickenSkullHeadModel.LAYER_LOCATION,
				() -> ChickenSkullHeadModel.createBodyLayer());
		event.registerLayerDefinition(GoatSkullHeadModel.LAYER_LOCATION, () -> GoatSkullHeadModel.createBodyLayer());
		event.registerLayerDefinition(RabbitSkullHeadModel.LAYER_LOCATION,
				() -> RabbitSkullHeadModel.createBodyLayer());
	}

	@SubscribeEvent
	public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
		event.registerItem(new IClientItemExtensions() {
			@Override
			public net.minecraft.client.model.Model getHumanoidArmorModel(ItemStack itemStack, net.minecraft.client.resources.model.EquipmentClientInfo.LayerType layerType, net.minecraft.client.model.Model original) {
				EntityModelSet models = Minecraft.getInstance().getEntityModels();
				ModelPart root = models.bakeLayer(ApronModel.LAYER_LOCATION);
				return new ApronModel(root);
			}
		}, ButchercraftItems.APRON.get());

		event.registerItem(new IClientItemExtensions() {
			@Override
			public net.minecraft.client.model.Model getHumanoidArmorModel(ItemStack itemStack, net.minecraft.client.resources.model.EquipmentClientInfo.LayerType layerType, net.minecraft.client.model.Model original) {
				EntityModelSet models = Minecraft.getInstance().getEntityModels();
				ModelPart root = models.bakeLayer(BootsModel.LAYER_LOCATION);
				return new BootsModel(root);
			}
		}, ButchercraftItems.BOOTS.get());

		event.registerItem(new IClientItemExtensions() {
			@Override
			public net.minecraft.client.model.Model getHumanoidArmorModel(ItemStack itemStack, net.minecraft.client.resources.model.EquipmentClientInfo.LayerType layerType, net.minecraft.client.model.Model original) {
				EntityModelSet models = Minecraft.getInstance().getEntityModels();
				ModelPart root = models.bakeLayer(BunnyEarsModel.LAYER_LOCATION);
				return new BunnyEarsModel(root);
			}
		}, ButchercraftItems.BLACK_BUNNY_EARS.get(), ButchercraftItems.BROWN_BUNNY_EARS.get(), ButchercraftItems.GOLD_BUNNY_EARS.get(), ButchercraftItems.SALT_BUNNY_EARS.get(), ButchercraftItems.SPLOTCHED_BUNNY_EARS.get(), ButchercraftItems.WHITE_BUNNY_EARS.get());

		event.registerItem(new IClientItemExtensions() {
			@Override
			public net.minecraft.client.model.Model getHumanoidArmorModel(ItemStack itemStack, net.minecraft.client.resources.model.EquipmentClientInfo.LayerType layerType, net.minecraft.client.model.Model original) {
				EntityModelSet models = Minecraft.getInstance().getEntityModels();
				ModelPart root = models.bakeLayer(BunnyTailModel.LAYER_LOCATION);
				return new BunnyTailModel(root);
			}
		}, ButchercraftItems.BLACK_BUNNY_TAIL.get(), ButchercraftItems.BROWN_BUNNY_TAIL.get(), ButchercraftItems.GOLD_BUNNY_TAIL.get(), ButchercraftItems.SALT_BUNNY_TAIL.get(), ButchercraftItems.SPLOTCHED_BUNNY_TAIL.get(), ButchercraftItems.WHITE_BUNNY_TAIL.get());

		event.registerItem(new IClientItemExtensions() {
			@Override
			public net.minecraft.client.model.Model getHumanoidArmorModel(ItemStack itemStack, net.minecraft.client.resources.model.EquipmentClientInfo.LayerType layerType, net.minecraft.client.model.Model original) {
				EntityModelSet models = Minecraft.getInstance().getEntityModels();
				ModelPart root = models.bakeLayer(ChickenMaskModel.LAYER_LOCATION);
				return new ChickenMaskModel(root);
			}
		}, ButchercraftItems.CHICKEN_MASK.get());

		event.registerItem(new IClientItemExtensions() {
			@Override
			public net.minecraft.client.model.Model getHumanoidArmorModel(ItemStack itemStack, net.minecraft.client.resources.model.EquipmentClientInfo.LayerType layerType, net.minecraft.client.model.Model original) {
				EntityModelSet models = Minecraft.getInstance().getEntityModels();
				ModelPart root = models.bakeLayer(CowHoodModel.LAYER_LOCATION);
				return new CowHoodModel(root);
			}
		}, ButchercraftItems.COW_HOOD.get());

		event.registerItem(new IClientItemExtensions() {
			@Override
			public net.minecraft.client.model.Model getHumanoidArmorModel(ItemStack itemStack, net.minecraft.client.resources.model.EquipmentClientInfo.LayerType layerType, net.minecraft.client.model.Model original) {
				EntityModelSet models = Minecraft.getInstance().getEntityModels();
				ModelPart root = models.bakeLayer(GlovesModel.LAYER_LOCATION);
				return new GlovesModel(root);
			}
		}, ButchercraftItems.GLOVES.get());

		event.registerItem(new IClientItemExtensions() {
			@Override
			public net.minecraft.client.model.Model getHumanoidArmorModel(ItemStack itemStack, net.minecraft.client.resources.model.EquipmentClientInfo.LayerType layerType, net.minecraft.client.model.Model original) {
				EntityModelSet models = Minecraft.getInstance().getEntityModels();
				ModelPart root = models.bakeLayer(GoatHoodModel.LAYER_LOCATION);
				return new GoatHoodModel(root);
			}
		}, ButchercraftItems.GOAT_HOOD.get());

		event.registerItem(new IClientItemExtensions() {
			@Override
			public net.minecraft.client.model.Model getHumanoidArmorModel(ItemStack itemStack, net.minecraft.client.resources.model.EquipmentClientInfo.LayerType layerType, net.minecraft.client.model.Model original) {
				EntityModelSet models = Minecraft.getInstance().getEntityModels();
				ModelPart root = models.bakeLayer(MaskModel.LAYER_LOCATION);
				return new MaskModel(root);
			}
		}, ButchercraftItems.MASK.get());

		event.registerItem(new IClientItemExtensions() {
			@Override
			public net.minecraft.client.model.Model getHumanoidArmorModel(ItemStack itemStack, net.minecraft.client.resources.model.EquipmentClientInfo.LayerType layerType, net.minecraft.client.model.Model original) {
				EntityModelSet models = Minecraft.getInstance().getEntityModels();
				ModelPart root = models.bakeLayer(PaperHatModel.LAYER_LOCATION);
				return new PaperHatModel(root);
			}
		}, ButchercraftItems.PAPER_HAT.get());

		event.registerItem(new IClientItemExtensions() {
			@Override
			public net.minecraft.client.model.Model getHumanoidArmorModel(ItemStack itemStack, net.minecraft.client.resources.model.EquipmentClientInfo.LayerType layerType, net.minecraft.client.model.Model original) {
				EntityModelSet models = Minecraft.getInstance().getEntityModels();
				ModelPart root = models.bakeLayer(PigHoodModel.LAYER_LOCATION);
				return new PigHoodModel(root);
			}
		}, ButchercraftItems.PIG_HOOD.get());

		event.registerItem(new IClientItemExtensions() {
			@Override
			public net.minecraft.client.model.Model getHumanoidArmorModel(ItemStack itemStack, net.minecraft.client.resources.model.EquipmentClientInfo.LayerType layerType, net.minecraft.client.model.Model original) {
				EntityModelSet models = Minecraft.getInstance().getEntityModels();
				ModelPart root = models.bakeLayer(SheepHoodModel.LAYER_LOCATION);
				return new SheepHoodModel(root);
			}
		}, ButchercraftItems.SHEEP_HOOD.get());

		event.registerItem(new IClientItemExtensions() {
			@Override
			public HumanoidModel.ArmPose getArmPose(LivingEntity entityLiving, InteractionHand hand,
													ItemStack itemStack) {
				if (!itemStack.isEmpty()) {
					if (entityLiving.getUsedItemHand() == hand && entityLiving.getUseItemRemainingTicks() > 0) {
						return ArmPoses.SOAP_ENUM_PROXY.getValue();
					}
				}
				return HumanoidModel.ArmPose.ITEM;
			}

			@Override
			public boolean applyForgeHandTransform(PoseStack poseStack, LocalPlayer player, HumanoidArm arm,
												   ItemStack itemInHand, float partialTick, float equipProcess, float swingProcess) {
				float f = player.getUseItemRemainingTicks() - partialTick + 1.0F;
				int i = arm == HumanoidArm.RIGHT ? 1 : -1;
				float i2 = arm == HumanoidArm.RIGHT ? -0.5f : 0.5f;
				poseStack.translate(i * 0.56F, -0.52F, -0.72F);
				float f2 = Mth.abs(Mth.cos(f / 8.0F * (float) Math.PI) * 0.5F);
				if (player.getUseItem() == itemInHand && player.isUsingItem()) {
					poseStack.mulPose(RenderUtil.createQuaternion(0, 90, 0, true));
					poseStack.translate(0.0, f2, i2);
				}
				return true;
			}
		}, ButchercraftItems.SOAP.get());

		event.registerFluidType(new IClientFluidTypeExtensions() {
			// 26.1: 流体贴纹理已迁移到原版客户端流体扩展体系, 这里仅保留相机遮罩与雾效修改

			@Override
			public net.minecraft.resources.Identifier getRenderOverlayTexture(Minecraft mc) {
				return net.minecraft.resources.Identifier.withDefaultNamespace("textures/block/water_still.png");
			}

			// 26.1: fog 修改走新 FogData 体系
			@Override
			public void modifyFogColor(Camera camera, float partialTick, ClientLevel level,
									   int renderDistance, float darkenWorldAmount, Vector4f fluidFogColor) {
				int color = 0xAF540A04;
				fluidFogColor.set((color >> 16 & 0xFF) / 255F, (color >> 8 & 0xFF) / 255F, (color & 0xFF) / 255F, 1F);
			}

			@Override
			public void modifyFogRender(Camera camera, @NotNull net.minecraft.client.renderer.fog.environment.FogEnvironment environment,
										float renderDistance, float partialTick, FogData fogData) {
				fogData.renderDistanceStart = -48F;
				fogData.renderDistanceEnd = Math.min(24F, renderDistance);
			}
		}, ButchercraftFluids.BLOOD.TYPE.get());
	}
}
