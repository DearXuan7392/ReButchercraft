package com.lance5057.butchercraft.workstations;

import net.minecraft.world.level.block.entity.BlockEntity;

import com.lance5057.butchercraft.platform.items.ModItemStackHandler;

public class BlockEntityItemHandler<T extends BlockEntity> extends ModItemStackHandler {
	final T be;

	public T getBlockEntity() {
		return be;
	}

	public BlockEntityItemHandler(T be, int size) {
		super(size);
		this.be = be;
	}
}
