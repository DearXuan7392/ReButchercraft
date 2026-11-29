package com.lance5057.butchercraft.platform;

import java.util.Set;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import com.lance5057.butchercraft.platform.BEFactory;
import com.lance5057.butchercraft.platform.services.IPlatformHelper;

/**
 * Fabric 端平台实现. 配置值暂用默认值, 后续可接入独立配置文件.
 */
public class FabricPlatformHelper implements IPlatformHelper {

	@Override
	public <T extends BlockEntity> BlockEntityType<T> createBlockEntityType(
			BEFactory<T> factory, Set<Block> blocks) {
		return net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder
				.<T>create(factory::create, blocks.toArray(Block[]::new)).build();
	}

	@Override
	public String getPlatformName() {
		return "Fabric";
	}

	@Override
	public boolean isModLoaded(String modId) {
		return net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded(modId);
	}

	@Override
	public boolean isDevelopmentEnvironment() {
		return net.fabricmc.loader.api.FabricLoader.getInstance().isDevelopmentEnvironment();
	}

	@Override
	public double breedingMultiplier() {
		return 0.1;
	}

	@Override
	public double ageMultiplier() {
		return 4;
	}

	@Override
	public double wildlifeNutrition() {
		return 0.3;
	}

	@Override
	public double hoodSpawnChance() {
		return 0.1;
	}

	@Override
	public double hoodArmyChance() {
		return 0.1;
	}

	@Override
	public int carcassEffectChance() {
		return 1000;
	}
}
