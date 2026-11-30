# Butchercraft

> Killing an animal nets barely a few bits, maybe some meat and a few leathers, and then the rest just disappears. Such a waste!
>
> 宰杀一只动物只能得到零星的几块肉、几张皮，剩下的部分就这么凭空消失了——多可惜！

本项目是 [Butchercraft](https://github.com/Lance5057/Butchercraft) 的 Minecraft 26.1 移植版，已适配 Fabric 与 NeoForge 双加载器。

| 项目 | 链接 |
|------|------|
| 原项目（NeoForge, 1.21+） | https://github.com/Lance5057/Butchercraft |
| 原项目 Modrinth 页面 | https://modrinth.com/mod/butchercraft |
| 本仓库（MC 26.1 移植版） | https://github.com/DearXuan7392/ReButchercraft |

## 功能一览

Butchercraft 添加了一套完整的屠宰系统，从宰杀到烹饪拆解整只动物，产出远多于原版：

- **屠刀 (Butcher Knife)**：锋利的专用刀具，快速宰杀动物并切割肉块
- **肉钩 (Meathook)**：成排的金属挂钩，悬挂动物尸体，分解大型生物更加轻松
- **屠宰台 (Butcher Block)**：用于分解小型动物的木制工作台
- **绞肉机 (Meat Grinder)**：将肉块绞成肉末，还能兼作灌肠机使用
- **新食材**：大量全新肉类与配套料理（原项目可与 [Extra Delight](https://modrinth.com/mod/extradelight) 联动）

面向模组包作者：肉钩/屠宰台的模型动画、屠刀的战利品表等均可通过 JSON 数据包扩展。

## 安装

从 [Releases](https://github.com/DearXuan7392/ReButchercraft/releases) 下载对应加载器的 jar，放入 mods 文件夹：

| 加载器 | 版本要求 |
|--------|---------|
| Fabric | Loader 0.20.1+, Fabric API 0.155.3+26.1.2 |
| NeoForge | 26.1.2.130+ |

可选依赖：JEI 29.x（查看研磨配方等）。

## 构建要求

- Java 25 (Minecraft 26.1)
- Gradle 9.2 (项目自带 wrapper)

## 构建产物

```bash
./gradlew :fabric:build :neoforge:build
```

构建输出位于 `target/<版本>+mc<MC版本>/` 目录：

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

## 协议与致谢

本项目与原项目均以 [CC-BY-NC-SA-4.0](./LICENSE.md) 协议开源：

- **原作者**：[Lance5057](https://github.com/Lance5057)
- **原项目贡献者**：Alan199921, Belathus, DivineAspect, FreneticScribbler, Lanse505, ParadigmOne, RoyalJelly, Skysom, unilock
- **26.1 移植与适配**：[DearXuan7392](https://github.com/DearXuan7392)

依据协议要求，分发或修改本项目时须署名原作者、注明修改内容、以相同协议（CC-BY-NC-SA-4.0 或后续版本）共享，且不得用于商业用途。
