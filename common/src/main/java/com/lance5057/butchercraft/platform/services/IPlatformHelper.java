package com.lance5057.butchercraft.platform.services;

import java.util.Set;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import com.lance5057.butchercraft.platform.BEFactory;

public interface IPlatformHelper {

	/**
	 * 创建方块实体类型. 26.1 的原版构造在各端可见性不同:
	 * NeoForge 提供 public 构造, Fabric 需使用 FabricBlockEntityTypeBuilder.
	 *
	 * @param factory 方块实体工厂
	 * @param blocks  有效的方块集合
	 * @return 方块实体类型
	 */
	<T extends BlockEntity> BlockEntityType<T> createBlockEntityType(
			BEFactory<T> factory, Set<Block> blocks);

	/**
	 * 获取当前平台的名称
	 *
	 * @return 当前平台的名称.
	 */
	String getPlatformName();

	/**
	 * 检查具有给定 ID 的模组是否已加载.
	 *
	 * @param modId 要检查是否已加载的模组 ID.
	 * @return 如果模组已加载则返回 true, 否则返回 false.
	 */
	boolean isModLoaded(String modId);

	/**
	 * 检查游戏当前是否处于开发环境.
	 *
	 * @return 如果处于开发环境则返回 true, 否则返回 false.
	 */
	boolean isDevelopmentEnvironment();

	// ---- 配置桥: common 代码读取配置值, 各端从自己的配置系统读取 ----

	/** 幼年动物成长时间倍率. */
	double breedingMultiplier();

	/** 动物可再次繁殖时间倍率. */
	double ageMultiplier();

	/** 野生动物营养值. */
	double wildlifeNutrition();

	/** 亡灵生物戴头套的概率. */
	double hoodSpawnChance();

	/** 亡灵戴头套后召唤动物群的概率. */
	double hoodArmyChance();

	/** 胴体施加血腥效果的间隔概率 (默认 1000). */
	int carcassEffectChance();

	/**
	 * 获取环境类型的名称字符串.
	 *
	 * @return 环境类型的名称.
	 */
	default String getEnvironmentName() {
		return isDevelopmentEnvironment() ? "development" : "production";
	}
}
