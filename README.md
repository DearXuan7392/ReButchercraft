# Butchercraft

Killing an animal nets barely a few bits, maybe some meat and a few leathers, and then the rest just disappears. Such a waste!

## 构建要求

- Java 25 (Minecraft 26.1)
- Gradle 9.2 (项目自带 wrapper)

## 双端支持

本项目已移植到 Minecraft 26.1, 支持 Fabric 与 NeoForge 双加载器:

| 加载器 | 版本要求 |
|--------|---------|
| Fabric | Loader 0.20.1+, Fabric API 0.155.3+26.1.2 |
| NeoForge | 26.1.2.130+ |

## 构建产物

```bash
./gradlew :fabric:build :neoforge:build
```

构建输出位于 `target/<版本>+mc<MC版本>/` 目录:

- `butchercraft-<版本>+mc26.1.2-fabric.jar`
- `butchercraft-<版本>+mc26.1.2-neoforge.jar`

## 项目结构

```
├── buildSrc/      # 共享 Gradle 插件 (butchercraft-common / butchercraft-loader)
├── common/        # 双端共享代码 (仅原版 API + 跨平台桥)
│   └── src/main/java/com/lance5057/butchercraft/
│       ├── platform/          # 跨平台注册桥 (Registrar / RegistrySupplier / Services)
│       └── platform/items/    # 跨平台物品栏 (ModItemStackHandler)
├── fabric/        # Fabric 专属 (入口, 平台实现, fabric.mod.json)
├── neoforge/      # NeoForge 专属 (入口, 事件类, FluidType, neoforge.mods.toml)
└── target/        # 构建输出
```

## 跨平台机制

- **注册桥**: common 代码通过 `Registrar`/`RegistrySupplier` 声明注册条目,
  neoforge 端由 `NeoForgeRegistrarBridge` 转为 `DeferredRegister` 注册,
  fabric 端在 `ButchercraftFabric` 入口中直接写入原版注册表.
- **平台服务**: `Services.PLATFORM` (Java ServiceLoader) 提供平台判断与配置读取.
- **物品栏**: `ModItemStackHandler` 实现原版 Container,
  NeoForge 端通过 `BlockEntityItemHandlerAdapter` 适配为 `ResourceHandler<ItemResource>`.

## 已知限制 (26.1 迁移)

- datagen 体系 (data 包) 因 26.1 API 大改暂未迁移, 备份于开发历史中
- JEI 配方列表注册待适配 26.1 RecipeDisplay 同步体系 (配方类别已注册)
- 独立方块模型 (meathook 动画模型) 渲染待迁移到 ModelEvent.RegisterStandalone
- Fabric 端 mob 战利品表清除使用反射 (NeoForge 端走 AT)
