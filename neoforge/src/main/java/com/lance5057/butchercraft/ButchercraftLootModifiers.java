package com.lance5057.butchercraft;

import com.mojang.serialization.MapCodec;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ButchercraftLootModifiers {
    // 26.1: NeoForge 自有注册表, 不走 common Registrar 桥, 直接用 DeferredRegister
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> GLM = DeferredRegister
            .create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, Butchercraft.MOD_ID);

    public static void register(IEventBus bus) {
        GLM.register(bus);
    }
}
