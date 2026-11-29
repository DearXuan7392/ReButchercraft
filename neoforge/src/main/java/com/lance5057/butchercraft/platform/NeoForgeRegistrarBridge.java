package com.lance5057.butchercraft.platform;

import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import com.lance5057.butchercraft.Butchercraft;

/**
 * NeoForge 端注册桥: 把 common 的 Registrar 条目包装为 DeferredRegister,
 * 在 mod 事件总线上注册, 并把 DeferredHolder 绑回 RegistrySupplier.
 */
public final class NeoForgeRegistrarBridge {

	private NeoForgeRegistrarBridge() {
	}

	public static void registerAll(IEventBus bus) {
		for (Registrar<?> registrar : Registrar.all()) {
			registerOne(registrar, bus);
		}
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	private static <T> void registerOne(Registrar<T> registrar, IEventBus bus) {
		DeferredRegister<T> dr = (DeferredRegister<T>) DeferredRegister.create(
				(ResourceKey) registrar.key(), Butchercraft.MOD_ID);
		for (RegistrySupplier<T> sup : registrar.entries()) {
			DeferredHolder<T, T> holder = (DeferredHolder<T, T>) dr.register(sup.name(), id -> sup.createValue());
			sup.bind(holder);
		}
		dr.register(bus);
	}
}
