package com.lance5057.butchercraft.platform;

import java.util.Set;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

/**
 * 方块实体工厂. 26.1 中 BlockEntityType.BlockEntitySupplier 为私有接口,
 * 跨平台代码使用此接口, 由平台实现转换为对应的工厂类型.
 */
@FunctionalInterface
public interface BEFactory<T extends BlockEntity> {
	T create(BlockPos pos, BlockState state);
}
