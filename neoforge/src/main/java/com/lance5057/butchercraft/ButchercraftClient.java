package com.lance5057.butchercraft;

import com.lance5057.butchercraft.blocks.AnimalHeadBlock;
import com.lance5057.butchercraft.client.block_models.ChickenHeadModel;
import com.lance5057.butchercraft.client.block_models.ChickenSkullHeadModel;
import com.lance5057.butchercraft.client.block_models.CowHeadModel;
import com.lance5057.butchercraft.client.block_models.CowSkullHeadModel;
import com.lance5057.butchercraft.client.block_models.GoatHeadModel;
import com.lance5057.butchercraft.client.block_models.GoatSkullHeadModel;
import com.lance5057.butchercraft.client.block_models.PigHeadModel;
import com.lance5057.butchercraft.client.block_models.PigSkullHeadModel;
import com.lance5057.butchercraft.client.block_models.RabbitHeadModel;
import com.lance5057.butchercraft.client.block_models.RabbitSkullHeadModel;
import com.lance5057.butchercraft.client.block_models.SheepHeadModel;
import com.lance5057.butchercraft.client.block_models.SheepSkullHeadModel;
import com.lance5057.butchercraft.workstations.butcherblock.ButcherBlockRenderer;
import com.lance5057.butchercraft.workstations.grinder.GrinderRenderer;
import com.lance5057.butchercraft.workstations.hook.MeatHookRenderer;

import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;

// 26.1: registerSkullModel 直接传 LayerLocation + 纹理; 额外模型注册待迁移 (ModelEvent.RegisterStandalone)
@EventBusSubscriber(value = Dist.CLIENT, modid = Butchercraft.MOD_ID)
public class ButchercraftClient {

	// @SubscribeEvent
	public static void setBERenderers() {
		BlockEntityRenderers.register(ButchercraftBlockEntities.MEAT_HOOK.get(), MeatHookRenderer::new);
		BlockEntityRenderers.register(ButchercraftBlockEntities.GRINDER.get(), GrinderRenderer::new);
		BlockEntityRenderers.register(ButchercraftBlockEntities.BUTCHER_BLOCK.get(), ButcherBlockRenderer::new);
	}

	@SubscribeEvent
	public static void registerFluidModels(RegisterFluidModelsEvent event) {
		// 血液无专属贴图, 复用原版水贴图并以固定血红 tint 染色
		FluidModel.Unbaked blood = new FluidModel.Unbaked(
				new Material(Identifier.withDefaultNamespace("block/water_still")),
				new Material(Identifier.withDefaultNamespace("block/water_flow")),
				new Material(Identifier.withDefaultNamespace("block/water_overlay")),
				BlockTintSources.constant(0x8B1E14));
		event.register(blood, ButchercraftFluids.BLOOD.FLUID::get, ButchercraftFluids.BLOOD.FLUID_FLOWING::get);
	}

	@SubscribeEvent
	public static void registerSkulls(EntityRenderersEvent.CreateSkullModels event) {
		event.registerSkullModel(AnimalHeadBlock.Types.COW, CowHeadModel.LAYER_LOCATION,
				Identifier.withDefaultNamespace("textures/entity/cow/cow.png"));
		event.registerSkullModel(AnimalHeadBlock.Types.CHICKEN, ChickenHeadModel.LAYER_LOCATION,
				Identifier.withDefaultNamespace("textures/entity/chicken.png"));
		event.registerSkullModel(AnimalHeadBlock.Types.GOAT, GoatHeadModel.LAYER_LOCATION,
				Identifier.withDefaultNamespace("textures/entity/goat/goat.png"));
		event.registerSkullModel(AnimalHeadBlock.Types.PIG, PigHeadModel.LAYER_LOCATION,
				Identifier.withDefaultNamespace("textures/entity/pig/pig.png"));
		event.registerSkullModel(AnimalHeadBlock.Types.SHEEP, SheepHeadModel.LAYER_LOCATION,
				Identifier.withDefaultNamespace("textures/entity/sheep/sheep.png"));
		event.registerSkullModel(AnimalHeadBlock.Types.COW_SKULL, CowSkullHeadModel.LAYER_LOCATION,
				Identifier.fromNamespaceAndPath(Butchercraft.MOD_ID, "textures/entity/cow.png"));
		event.registerSkullModel(AnimalHeadBlock.Types.CHICKEN_SKULL, ChickenSkullHeadModel.LAYER_LOCATION,
				Identifier.fromNamespaceAndPath(Butchercraft.MOD_ID, "textures/entity/chicken.png"));
		event.registerSkullModel(AnimalHeadBlock.Types.GOAT_SKULL, GoatSkullHeadModel.LAYER_LOCATION,
				Identifier.fromNamespaceAndPath(Butchercraft.MOD_ID, "textures/entity/goat.png"));
		event.registerSkullModel(AnimalHeadBlock.Types.PIG_SKULL, PigSkullHeadModel.LAYER_LOCATION,
				Identifier.fromNamespaceAndPath(Butchercraft.MOD_ID, "textures/entity/pig.png"));
		event.registerSkullModel(AnimalHeadBlock.Types.RABBIT_SKULL, RabbitSkullHeadModel.LAYER_LOCATION,
				Identifier.fromNamespaceAndPath(Butchercraft.MOD_ID, "textures/entity/rabbit.png"));
		event.registerSkullModel(AnimalHeadBlock.Types.SHEEP_SKULL, SheepSkullHeadModel.LAYER_LOCATION,
				Identifier.fromNamespaceAndPath(Butchercraft.MOD_ID, "textures/entity/sheep.png"));

		event.registerSkullModel(AnimalHeadBlock.Types.RABBIT_BLACK, RabbitHeadModel.LAYER_LOCATION,
				Identifier.withDefaultNamespace("textures/entity/rabbit/black.png"));
		event.registerSkullModel(AnimalHeadBlock.Types.RABBIT_BROWN, RabbitHeadModel.LAYER_LOCATION,
				Identifier.withDefaultNamespace("textures/entity/rabbit/brown.png"));
		event.registerSkullModel(AnimalHeadBlock.Types.RABBIT_GOLD, RabbitHeadModel.LAYER_LOCATION,
				Identifier.withDefaultNamespace("textures/entity/rabbit/gold.png"));
		event.registerSkullModel(AnimalHeadBlock.Types.RABBIT_SALT, RabbitHeadModel.LAYER_LOCATION,
				Identifier.withDefaultNamespace("textures/entity/rabbit/salt.png"));
		event.registerSkullModel(AnimalHeadBlock.Types.RABBIT_SPLOTCHED, RabbitHeadModel.LAYER_LOCATION,
				Identifier.withDefaultNamespace("textures/entity/rabbit/white_splotched.png"));
		event.registerSkullModel(AnimalHeadBlock.Types.RABBIT_WHITE, RabbitHeadModel.LAYER_LOCATION,
				Identifier.withDefaultNamespace("textures/entity/rabbit/white.png"));
	}
}
