package com.lance5057.butchercraft;



import com.lance5057.butchercraft.platform.Registrar;
import com.lance5057.butchercraft.platform.RegistrySupplier;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

public class ButchercraftFabric implements ModInitializer {

	@Override
	public void onInitialize() {
		Butchercraft.touchRegistrars();
		Butchercraft.init();
		registerFabricOnlyItems();
		registerRegistrarEntries();
		registerTabContents();
	}

	/**
	 * Fabric 端专属条目: 血液流体体系依赖 NeoForge 注册 (ButchercraftFluids), 本端未实现流体,
	 * 注册非流体版血桶, 保证共享数据文件(配方/战利品表/进度)引用的 butchercraft:blood_fluid_bucket 可解析.
	 */
	private static void registerFabricOnlyItems() {
		ButchercraftItems.ITEMS.register("blood_fluid_bucket",
				regKey -> new Item(new Item.Properties().setId(regKey).craftRemainder(Items.BUCKET).stacksTo(1)));
	}

	/** 跨平台注册桥: 将 common 收集的全部条目写入原版注册表并绑定 RegistrySupplier. */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	private static void registerRegistrarEntries() {
		for (Registrar<?> registrar : Registrar.all()) {
			Registry builtin = (Registry) BuiltInRegistries.REGISTRY.get(registrar.key().identifier())
					.map(java.util.function.Function.identity())
					.map(Holder::value)
					.orElseThrow(() -> new IllegalStateException("Unknown registry: " + registrar.key().identifier()));
			for (RegistrySupplier sup : registrar.entries()) {
				Object value = sup.createValue();
				Registry.register(builtin, sup.id(), value);
				sup.bind(() -> builtin.getValue(sup.id()));
			}
		}
	}

	/** 创造模式物品栏填充: 接入 common 公共逻辑 (与 NeoForge 端 BuildCreativeModeTabContentsEvent 对应). */
	private static void registerTabContents() {
		CreativeModeTabEvents.modifyOutputEvent(
				ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(Butchercraft.MOD_ID, "items")))
				.register(output -> ButchercraftCreativeTabs.acceptTabItems(output::accept));

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS)
				.register(output -> ButchercraftCreativeTabs.acceptSkullItems(output::accept));
	}
}
