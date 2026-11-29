package com.lance5057.butchercraft.platform;

import java.util.Set;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLLoader;

import com.lance5057.butchercraft.ButchercraftConfig;
import com.lance5057.butchercraft.platform.BEFactory;
import com.lance5057.butchercraft.platform.services.IPlatformHelper;

public class NeoForgePlatformHelper implements IPlatformHelper {

	@Override
	public <T extends BlockEntity> BlockEntityType<T> createBlockEntityType(
			BEFactory<T> factory, Set<Block> blocks) {
		return new BlockEntityType<>(factory::create, blocks);
	}

	@Override
	public String getPlatformName() {
		return "NeoForge";
	}

	@Override
	public boolean isModLoaded(String modId) {
		return ModList.get().isLoaded(modId);
	}

	@Override
	public boolean isDevelopmentEnvironment() {
		return !FMLLoader.getCurrent().isProduction();
	}

	@Override
	public double breedingMultiplier() {
		return ButchercraftConfig.BREEDING_MULTIPLIER.get();
	}

	@Override
	public double ageMultiplier() {
		return ButchercraftConfig.AGE_MULTIPLIER.get();
	}

	@Override
	public double wildlifeNutrition() {
		return ButchercraftConfig.WILDLIFE_NUTRITION.get();
	}

	@Override
	public double hoodSpawnChance() {
		return ButchercraftConfig.HOOD_SPAWN_CHANCE.get();
	}

	@Override
	public double hoodArmyChance() {
		return ButchercraftConfig.HOOD_ARMY_CHANCE.get();
	}

	@Override
	public int carcassEffectChance() {
		return ButchercraftConfig.CARCASS_EFFECT_CHANCE.get();
	}
}
