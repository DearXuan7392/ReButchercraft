1. 此项目是 Butchercraft 的移植版 (项目名 ReButchercraft), 支持 Fabric 与 NeoForge 双加载器
2. 项目结构: 多项目布局 (buildSrc/common/fabric/neoforge)
   - buildSrc: 共享 Gradle 插件 (butchercraft-common / butchercraft-loader)
   - common: 仅使用原版代码与跨平台桥
     - platform/: 注册桥 Registrar/RegistrySupplier, neoforge 端由 NeoForgeRegistrarBridge
       包装为 DeferredRegister, fabric 端直接 Registry.register
     - platform/items/: 跨平台物品栏 ModItemStackHandler
   - neoforge: NeoForge 专属代码 (入口 ButchercraftNeoForge, 事件类, FluidType 等)
   - fabric: Fabric 专属代码 (入口 ButchercraftFabric, 平台实现)
3. 善用 mc-source MCP 工具来获取 mc 源码并分析
