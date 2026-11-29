package com.lance5057.butchercraft.platform.items;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

/**
 * 把 common 的 ModItemStackHandler 暴露为 NeoForge 26.1 的 ResourceHandler&lt;ItemResource&gt;.
 * IItemHandler 已被新的 transfer API 取代.
 */
public class BlockEntityItemHandlerAdapter implements ResourceHandler<ItemResource> {

	private final ModItemStackHandler container;

	public BlockEntityItemHandlerAdapter(ModItemStackHandler container) {
		this.container = container;
	}

	@Override
	public int size() {
		return container.getContainerSize();
	}

	@Override
	@NonNull
	public ItemResource getResource(int slot) {
		return ItemResource.of(container.getItem(slot));
	}

	@Override
	public long getAmountAsLong(int slot) {
		return container.getItem(slot).getCount();
	}

	@Override
	public long getCapacityAsLong(int slot, @Nullable ItemResource resource) {
		if (resource == null || resource.isEmpty())
			return 0;
		return Math.min(container.getStackLimit(slot, resource.toStack(1)), resource.getMaxStackSize());
	}

	@Override
	public boolean isValid(int slot, @NonNull ItemResource resource) {
		return container.isItemValid(slot, resource.toStack(1));
	}

	@Override
	public int insert(int slot, @NonNull ItemResource resource, int amount, @Nullable TransactionContext transaction) {
		if (amount <= 0 || resource.isEmpty())
			return 0;
		ItemStack stack = resource.toStack(amount);
		ItemStack remainder = container.insertItem(slot, stack, transaction == null);
		return amount - remainder.getCount();
	}

	@Override
	public int extract(int slot, @NonNull ItemResource resource, int amount, @Nullable TransactionContext transaction) {
		if (amount <= 0 || resource.isEmpty())
			return 0;
		ItemStack current = container.getItem(slot);
		if (!resource.matches(current))
			return 0;
		ItemStack extracted = container.extractItem(slot, amount, transaction == null);
		return extracted.getCount();
	}
}
