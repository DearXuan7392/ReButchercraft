package com.lance5057.butchercraft;

import java.util.function.Function;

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

import net.fabricmc.api.ClientModInitializer;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.Equippable;

import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;

/**
 * Fabric 端客户端注册: 盔甲模型层与盔甲渲染器, 对应 NeoForge 端 ButchercraftModClientEvents.
 *
 * <p>26.1 的盔甲渲染由 equipment 资源驱动 (common 资源两端共享), 模型替换在 Fabric 端通过
 * Fabric API 的 ArmorRenderer 实现: 注册后 Fabric 的 HumanoidArmorLayerMixin 会完全接管
 * 对应物品的盔甲渲染, 直接提交自定义 HumanoidModel.
 */
public class ButchercraftFabricClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		registerLayerDefinitions();
		registerArmorRenderers();
	}

	private static void registerLayerDefinitions() {
		ModelLayerRegistry.registerModelLayer(PaperHatModel.LAYER_LOCATION, () -> LayerDefinition
				.create(PaperHatModel.createLayer(new net.minecraft.client.model.geom.builders.CubeDeformation(0.5F)), 32, 32));
		ModelLayerRegistry.registerModelLayer(ApronModel.LAYER_LOCATION,
				() -> LayerDefinition.create(ApronModel.createLayer(new net.minecraft.client.model.geom.builders.CubeDeformation(1.0F)), 32, 32));
		ModelLayerRegistry.registerModelLayer(GlovesModel.LAYER_LOCATION, () -> LayerDefinition
				.create(GlovesModel.createLayer(new net.minecraft.client.model.geom.builders.CubeDeformation(1.0F)), 32, 32));
		ModelLayerRegistry.registerModelLayer(BootsModel.LAYER_LOCATION,
				() -> LayerDefinition.create(BootsModel.createLayer(new net.minecraft.client.model.geom.builders.CubeDeformation(1.0F)), 32, 32));
		ModelLayerRegistry.registerModelLayer(MaskModel.LAYER_LOCATION,
				() -> LayerDefinition.create(MaskModel.createLayer(new net.minecraft.client.model.geom.builders.CubeDeformation(1.0F)), 32, 32));
		ModelLayerRegistry.registerModelLayer(BunnyEarsModel.LAYER_LOCATION, () -> LayerDefinition
				.create(BunnyEarsModel.createLayer(new net.minecraft.client.model.geom.builders.CubeDeformation(0.5F)), 16, 16));
		ModelLayerRegistry.registerModelLayer(BunnyTailModel.LAYER_LOCATION, () -> LayerDefinition
				.create(BunnyTailModel.createLayer(new net.minecraft.client.model.geom.builders.CubeDeformation(0.5F)), 16, 16));
		ModelLayerRegistry.registerModelLayer(PigHoodModel.LAYER_LOCATION, () -> LayerDefinition
				.create(PigHoodModel.createLayer(new net.minecraft.client.model.geom.builders.CubeDeformation(1.0F)), 64, 64));
		ModelLayerRegistry.registerModelLayer(GoatHoodModel.LAYER_LOCATION, () -> LayerDefinition
				.create(GoatHoodModel.createLayer(new net.minecraft.client.model.geom.builders.CubeDeformation(1.0F)), 64, 64));
		ModelLayerRegistry.registerModelLayer(CowHoodModel.LAYER_LOCATION, () -> LayerDefinition
				.create(CowHoodModel.createLayer(new net.minecraft.client.model.geom.builders.CubeDeformation(1.0F)), 64, 64));
		ModelLayerRegistry.registerModelLayer(SheepHoodModel.LAYER_LOCATION, () -> LayerDefinition
				.create(SheepHoodModel.createLayer(new net.minecraft.client.model.geom.builders.CubeDeformation(1.0F)), 64, 64));
		ModelLayerRegistry.registerModelLayer(ChickenMaskModel.LAYER_LOCATION, () -> LayerDefinition
				.create(ChickenMaskModel.createLayer(new net.minecraft.client.model.geom.builders.CubeDeformation(1.0F)), 64, 32));
	}

	private static void registerArmorRenderers() {
		registerArmorRenderer(ApronModel.LAYER_LOCATION, ApronModel::new, ButchercraftItems.APRON.get());
		registerArmorRenderer(BootsModel.LAYER_LOCATION, BootsModel::new, ButchercraftItems.BOOTS.get());
		registerArmorRenderer(GlovesModel.LAYER_LOCATION, GlovesModel::new, ButchercraftItems.GLOVES.get());
		registerArmorRenderer(MaskModel.LAYER_LOCATION, MaskModel::new, ButchercraftItems.MASK.get());
		registerArmorRenderer(PaperHatModel.LAYER_LOCATION, PaperHatModel::new, ButchercraftItems.PAPER_HAT.get());
		registerArmorRenderer(ChickenMaskModel.LAYER_LOCATION, ChickenMaskModel::new, ButchercraftItems.CHICKEN_MASK.get());
		registerArmorRenderer(CowHoodModel.LAYER_LOCATION, CowHoodModel::new, ButchercraftItems.COW_HOOD.get());
		registerArmorRenderer(GoatHoodModel.LAYER_LOCATION, GoatHoodModel::new, ButchercraftItems.GOAT_HOOD.get());
		registerArmorRenderer(PigHoodModel.LAYER_LOCATION, PigHoodModel::new, ButchercraftItems.PIG_HOOD.get());
		registerArmorRenderer(SheepHoodModel.LAYER_LOCATION, SheepHoodModel::new, ButchercraftItems.SHEEP_HOOD.get());
		registerArmorRenderer(BunnyEarsModel.LAYER_LOCATION, BunnyEarsModel::new, ButchercraftItems.BLACK_BUNNY_EARS.get(),
				ButchercraftItems.BROWN_BUNNY_EARS.get(), ButchercraftItems.GOLD_BUNNY_EARS.get(),
				ButchercraftItems.SALT_BUNNY_EARS.get(), ButchercraftItems.SPLOTCHED_BUNNY_EARS.get(),
				ButchercraftItems.WHITE_BUNNY_EARS.get());
		registerArmorRenderer(BunnyTailModel.LAYER_LOCATION, BunnyTailModel::new, ButchercraftItems.BLACK_BUNNY_TAIL.get(),
				ButchercraftItems.BROWN_BUNNY_TAIL.get(), ButchercraftItems.GOLD_BUNNY_TAIL.get(),
				ButchercraftItems.SALT_BUNNY_TAIL.get(), ButchercraftItems.SPLOTCHED_BUNNY_TAIL.get(),
				ButchercraftItems.WHITE_BUNNY_TAIL.get());
	}

	private static void registerArmorRenderer(ModelLayerLocation location, Function<ModelPart, ? extends HumanoidModel<HumanoidRenderState>> factory,
			net.minecraft.world.level.ItemLike... items) {
		ArmorRenderer.register((poseStack, submitNodeCollector, stack, state, slot, light, contextModel) ->
				submitCustomArmorModel(poseStack, submitNodeCollector, stack, state, slot, light, location, factory), items);
	}

	private static <M extends HumanoidModel<HumanoidRenderState>> void submitCustomArmorModel(PoseStack poseStack,
			SubmitNodeCollector submitNodeCollector, ItemStack stack, HumanoidRenderState state, EquipmentSlot slot,
			int light, ModelLayerLocation location, Function<ModelPart, M> factory) {
		EntityModelSet models = Minecraft.getInstance().getEntityModels();
		M model = factory.apply(models.bakeLayer(location));
		submitNodeCollector.submitModel(model, state, poseStack,
				RenderTypes.armorCutoutNoCull(armorTexture(stack, slot)), light, OverlayTexture.NO_OVERLAY, -1, null, 0, null);
	}

	/** 由 EQUIPPABLE 组件的 asset_id 推导 equipment 纹理路径, 与 vanilla EquipmentClientInfo.Layer.getTextureLocation 一致. */
	private static Identifier armorTexture(ItemStack stack, EquipmentSlot slot) {
		Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
		ResourceKey<EquipmentAsset> asset = equippable == null ? null : equippable.assetId().orElse(null);
		String layerType = slot == EquipmentSlot.LEGS ? "humanoid_leggings" : "humanoid";
		return asset.identifier().withPath(path -> "textures/entity/equipment/" + layerType + "/" + path + ".png");
	}
}

