package com.lance5057.butchercraft;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

import com.lance5057.butchercraft.platform.NeoForgeRegistrarBridge;

@Mod(Butchercraft.MOD_ID)
public class ButchercraftNeoForge {

	public ButchercraftNeoForge(IEventBus modEventBus, ModContainer container) {
		// 触发各注册类的静态初始化, 让 Registrar 收集全部条目
		Butchercraft.touchRegistrars();
		// fluids 注册类属于 neoforge, 额外触发
		var ignoreFluid = ButchercraftFluids.BLOOD;

		NeoForgeRegistrarBridge.registerAll(modEventBus);
		// FluidType 是 NeoForge 自有注册表, 单独注册
		ButchercraftFluids.FLUID_TYPES.register(modEventBus);
		// Global Loot Modifier 序列化器同属 NeoForge 注册表
		ButchercraftLootModifiers.register(modEventBus);

		container.registerConfig(ModConfig.Type.COMMON, ButchercraftConfig.spec);

		modEventBus.addListener(ButchercraftModEvents::addSkulls);
		modEventBus.addListener(this::setupClient);
		modEventBus.addListener(this::setupCommon);
	}

	private void setupClient(FMLClientSetupEvent event) {
		event.enqueueWork(() -> {
			ButchercraftClient.setBERenderers();
		});
	}

	private void setupCommon(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			Butchercraft.init();
			// 26.1: FireBlock#setFlammable 仍为 private, 可燃性改由 DataMap (blocks_flammability) 提供, 见 datagen
		});
	}
}
