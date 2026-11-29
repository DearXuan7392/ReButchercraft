package com.lance5057.butchercraft.platform;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;

import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

import com.lance5057.butchercraft.Butchercraft;

/**
 * 跨平台注册桥. common 代码通过它收集注册条目,
 * 各端入口在正确的注册时机将条目写入原版注册表:
 * <ul>
 * <li>NeoForge: 包装为 DeferredRegister 在 mod 事件总线上注册</li>
 * <li>Fabric: 在 ModInitializer 中直接写入原版注册表</li>
 * </ul>
 * 注册条目工厂接收该条目的 {@link ResourceKey}, 用于 {@code Properties.setId}.
 */
public final class Registrar<T> {
	/** 所有已创建的 Registrar, 按创建顺序排列, 各端入口遍历此列表完成注册. */
	private static final List<Registrar<?>> ALL = new ArrayList<>();

	private final ResourceKey<net.minecraft.core.Registry<T>> key;
	private final List<RegistrySupplier<T>> entries = new ArrayList<>();

	public Registrar(ResourceKey<net.minecraft.core.Registry<T>> key) {
		this.key = key;
		ALL.add(this);
	}

	public static List<Registrar<?>> all() {
		return Collections.unmodifiableList(ALL);
	}

	public ResourceKey<net.minecraft.core.Registry<T>> key() {
		return key;
	}

	public List<RegistrySupplier<T>> entries() {
		return Collections.unmodifiableList(entries);
	}

	/** 注册条目, 保留条目的具体类型 (如 Block 的子类). */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public <I extends T> RegistrySupplier<I> register(String name, Function<ResourceKey<T>, I> factory) {
		RegistrySupplier supplier = new RegistrySupplier<>((ResourceKey) key, name, (Function) factory);
		entries.add(supplier);
		return supplier;
	}

	public Identifier id(String name) {
		return Identifier.fromNamespaceAndPath(Butchercraft.MOD_ID, name);
	}
}
