package com.lance5057.butchercraft.platform;

import java.util.ServiceLoader;

import com.lance5057.butchercraft.Butchercraft;
import com.lance5057.butchercraft.platform.services.IPlatformHelper;

// 服务加载器是 Java 的内置功能, 允许我们定位在不同环境之间有所不同的接口实现.
// 在 MultiLoader 的上下文中, 我们使用此功能来访问 common 代码中的模拟 API,
// 该 API 在运行时会被替换为平台特定的实现.
public class Services {

	public static final IPlatformHelper PLATFORM = load(IPlatformHelper.class);

	public static <T> T load(Class<T> clazz) {
		final T loadedService = ServiceLoader.load(clazz, Services.class.getClassLoader())
				.findFirst()
				.orElseThrow(() -> new NullPointerException("Failed to load service for " + clazz.getName()));
		Butchercraft.logger.debug("Loaded {} for service {}", loadedService, clazz);
		return loadedService;
	}
}
