1. 此项目是我的世界 26.1 的 Fabric + NeoForge 双端 Mod, 必须使用 Java 25 运行
2. 26.1 版本无混淆, 直接使用 Mojang 官方映射 (类名如 ResourceLocation 已更名为 Identifier)
3. 项目结构: 多项目布局 (common/fabric/neoforge), 参考 EasyHopper 项目
   - common: 仅使用原版代码与跨平台桥 (platform/Registrar + RegistrySupplier)
   - neoforge: NeoForge 专属代码 (入口 ButchercraftNeoForge, 事件类, FluidType 等)
   - fabric: Fabric 专属代码 (入口 ButchercraftFabric, 平台实现)
4. 注册跨平台桥: common 中用 Registrar/RegistrySupplier 收集条目, neoforge 端由
   NeoForgeRegistrarBridge 包装为 DeferredRegister, fabric 端直接 Registry.register.
   工厂签名是 Function<ResourceKey<T>, T>, 用于 Properties.setId.
5. 26.1 常见 API 变化:
   - MobEffect.applyEffectTick 签名 (ServerLevel, LivingEntity, int) 返回 boolean
   - Entity.spawn 用 EntitySpawnReason 替代 MobSpawnType
   - MobEffects 常量改名: CONFUSION->NAUSEA, DAMAGE_BOOST->STRENGTH, MOVEMENT_SLOWDOWN->SLOWNESS
   - 动物类移入子包 (animal.cow.Cow, animal.rabbit.Rabbit 等)
   - FoodProperties.Builder 的 effect/fast 已移除 (迁移到 Consumable 组件)
   - BlockEntity 存取用 ValueInput/ValueOutput
   - Block.onRemove 改为 affectNeighborsAfterRemoval
   - Level.getRecipeManager() 改为 level.recipeAccess()
   - EventBusSubscriber 注解不再有 bus 属性
   - NeoForge 物品容量 API 改为 Capabilities.Item.BLOCK + ResourceHandler<ItemResource>
6. datagen (data 包) 已备份在 .temp/datagen-backup, 26.1 的 datagen API 大改, 待重写
7. 善用 mc-source MCP 工具来获取 mc 源码并分析
