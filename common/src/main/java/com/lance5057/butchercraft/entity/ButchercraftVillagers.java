package com.lance5057.butchercraft.entity;

import java.util.HashSet;

import com.google.common.collect.ImmutableSet;
import com.lance5057.butchercraft.Butchercraft;
import com.lance5057.butchercraft.ButchercraftBlocks;
import com.lance5057.butchercraft.platform.Registrar;
import com.lance5057.butchercraft.platform.RegistrySupplier;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.level.block.state.BlockState;

public class ButchercraftVillagers {
	public static final Registrar<PoiType> POI_TYPES = new Registrar<>(Registries.POINT_OF_INTEREST_TYPE);
	public static final Registrar<VillagerProfession> PROFESSIONS = new Registrar<>(Registries.VILLAGER_PROFESSION);

	private static final ResourceKey<PoiType> SLAUGHTER_POI_KEY = ResourceKey.create(Registries.POINT_OF_INTEREST_TYPE,
			Identifier.fromNamespaceAndPath(Butchercraft.MOD_ID, "slaughter_poi"));

	public static final RegistrySupplier<PoiType> SLAUGHTER_POI = POI_TYPES.register("slaughter_poi", regKey -> {
		HashSet<BlockState> s = new HashSet<BlockState>();
		s.addAll(ButchercraftBlocks.MEAT_HOOK.get().getStateDefinition().getPossibleStates());
		s.addAll(ButchercraftBlocks.BUTCHER_BLOCK.get().getStateDefinition().getPossibleStates());
		return new PoiType(s, 1, 1);
	});

	public static final RegistrySupplier<VillagerProfession> SLAUGHTER_PROFESSION = PROFESSIONS.register(
			"slaughter_profession",
			regKey -> new VillagerProfession(
					Component.translatable("entity." + Butchercraft.MOD_ID + ".villager.slaughter_profession"),
					holder -> holder.is(SLAUGHTER_POI_KEY),
					holder -> holder.is(SLAUGHTER_POI_KEY),
					ImmutableSet.of(),
					ImmutableSet.of(),
					SoundEvents.VILLAGER_WORK_BUTCHER,
					new Int2ObjectOpenHashMap<>()));

	// TODO: 26.1 村民交易改为数据驱动的 VillagerTrade/TradeSet 注册表, 交易数据待迁移
	public static void fillTradeData() {
	}
}
