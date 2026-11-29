package com.lance5057.butchercraft.platform;

import java.util.function.Function;
import java.util.function.Supplier;

import net.minecraft.resources.Identifier;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;

import com.lance5057.butchercraft.Butchercraft;

/**
 * 注册条目的延迟供应器. 注册前 {@link #get()} 会抛出异常,
 * 注册完成后由各端平台桥绑定到注册表条目, get() 反映注册表实际值.
 */
public final class RegistrySupplier<T> implements Supplier<T> {
	private final ResourceKey<net.minecraft.core.Registry<T>> registryKey;
	private final String name;
	private final Function<ResourceKey<T>, T> factory;
	private Supplier<T> delegate;

	public RegistrySupplier(ResourceKey<net.minecraft.core.Registry<T>> registryKey, String name,
			Function<ResourceKey<T>, T> factory) {
		this.registryKey = registryKey;
		this.name = name;
		this.factory = factory;
	}

	public ResourceKey<net.minecraft.core.Registry<T>> registryKey() {
		return registryKey;
	}

	public String name() {
		return name;
	}

	public Identifier id() {
		return Identifier.fromNamespaceAndPath(Butchercraft.MOD_ID, name);
	}

	/** 该条目的注册表键. */
	public ResourceKey<T> key() {
		return ResourceKey.create(registryKey, id());
	}

	public Function<ResourceKey<T>, T> factory() {
		return factory;
	}

	/** 调用工厂构造条目实例, 注册时由平台桥使用. */
	public T createValue() {
		return factory.apply(key());
	}

	/** 由平台实现绑定到实际注册表条目, 绑定后 get() 直接委托. */
	public void bind(Supplier<T> delegate) {
		this.delegate = delegate;
	}

	public boolean isBound() {
		return delegate != null;
	}

	@Override
	public T get() {
		if (delegate == null) {
			throw new IllegalStateException("Registry entry not yet bound: " + id());
		}
		return delegate.get();
	}

	/** 获取该条目在注册表中的 Holder, 供需要 Holder 的原版 API 使用. */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public Holder asHolder() {
		net.minecraft.core.Registry reg = (net.minecraft.core.Registry) net.minecraft.core.registries.BuiltInRegistries.REGISTRY
				.get(registryKey().identifier())
				.map(java.util.function.Function.identity())
				.map(h -> h.value())
				.orElseThrow(() -> new IllegalStateException("Unknown registry: " + registryKey().identifier()));
		return reg.wrapAsHolder(get());
	}
}
