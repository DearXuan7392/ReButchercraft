package com.lance5057.butchercraft.platform.items;

import org.jspecify.annotations.NonNull;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.NonNullList;

/**
 * 跨平台物品栏实现, 替代 NeoForge 的 ItemStackHandler.
 * 实现原版 {@link Container} 以便菜单 Slot 直接使用,
 * NeoForge 端通过适配器暴露为 IItemHandler.
 */
public class ModItemStackHandler implements Container {

	protected NonNullList<ItemStack> stacks = NonNullList.create();

	public ModItemStackHandler() {
	}

	public ModItemStackHandler(int size) {
		resize(size);
	}

	public void resize(int size) {
		stacks = NonNullList.withSize(size, ItemStack.EMPTY);
	}

	/** 条目变更回调, 供方块实体同步使用. */
	protected void onContentsChanged(int slot) {
	}

	/** 该槽位是否允许放入物品. */
	public boolean isItemValid(int slot, @NonNull ItemStack stack) {
		return true;
	}

	/** 单槽最大数量, 供子类覆写. */
	protected int getStackLimit(int slot, @NonNull ItemStack stack) {
		return getMaxStackSize(stack);
	}

	public int getSlots() {
		return stacks.size();
	}

	/** NeoForge 风格访问别名. */
	public ItemStack getStackInSlot(int slot) {
		return getItem(slot);
	}

	public void setStackInSlot(int slot, @NonNull ItemStack stack) {
		setItem(slot, stack);
	}

	/**
	 * NeoForge 风格插入, simulate 为 true 时不修改内容.
	 */
	public ItemStack insertItem(int slot, @NonNull ItemStack stack, boolean simulate) {
		if (stack.isEmpty())
			return ItemStack.EMPTY;

		if (!isItemValid(slot, stack))
			return stack;

		ItemStack existing = getItem(slot);

		int limit = Math.min(getStackLimit(slot, stack), stack.getMaxStackSize());

		if (!existing.isEmpty()) {
			if (!ItemStack.isSameItemSameComponents(stack, existing))
				return stack;

			int space = limit - existing.getCount();
			if (space <= 0)
				return stack;
			if (stack.getCount() <= space)
				return ItemStack.EMPTY;
			return stack.copyWithCount(stack.getCount() - space);
		}

		int space = limit;

		if (space <= 0)
			return stack;

		boolean reachedLimit = stack.getCount() > space;

		if (!simulate) {
			if (existing.isEmpty()) {
				setItem(slot, reachedLimit ? stack.copyWithCount(space) : stack.copy());
			} else {
				existing.grow(reachedLimit ? space : stack.getCount());
			}
			onContentsChanged(slot);
		}

		return reachedLimit ? stack.copyWithCount(stack.getCount() - space) : ItemStack.EMPTY;
	}

	/**
	 * NeoForge 风格提取, simulate 为 true 时不修改内容.
	 */
	public ItemStack extractItem(int slot, int amount, boolean simulate) {
		if (amount == 0)
			return ItemStack.EMPTY;

		ItemStack stackInSlot = getItem(slot);

		if (stackInSlot.isEmpty())
			return ItemStack.EMPTY;

		if (simulate) {
			if (stackInSlot.getCount() < amount) {
				return stackInSlot.copy();
			} else {
				ItemStack copy = stackInSlot.copy();
				copy.setCount(amount);
				return copy;
			}
		} else {
			int m = Math.min(stackInSlot.getCount(), amount);
			ItemStack removed = removeItem(slot, m);
			onContentsChanged(slot);
			return removed;
		}
	}

	@Override
	public int getContainerSize() {
		return stacks.size();
	}

	@Override
	public boolean isEmpty() {
		for (ItemStack stack : stacks)
			if (!stack.isEmpty())
				return false;
		return true;
	}

	@Override
	@NonNull
	public ItemStack getItem(int slot) {
		return slot >= 0 && slot < stacks.size() ? stacks.get(slot) : ItemStack.EMPTY;
	}

	@Override
	@NonNull
	public ItemStack removeItem(int slot, int count) {
		if (slot < 0 || slot >= stacks.size())
			return ItemStack.EMPTY;
		ItemStack stack = stacks.get(slot);
		if (stack.isEmpty())
			return ItemStack.EMPTY;
		ItemStack removed = stack.split(count);
		if (stack.isEmpty())
			stacks.set(slot, ItemStack.EMPTY);
		onContentsChanged(slot);
		return removed;
	}

	@Override
	@NonNull
	public ItemStack removeItemNoUpdate(int slot) {
		if (slot < 0 || slot >= stacks.size())
			return ItemStack.EMPTY;
		ItemStack stack = stacks.get(slot);
		stacks.set(slot, ItemStack.EMPTY);
		return stack;
	}

	@Override
	public void setItem(int slot, @NonNull ItemStack stack) {
		if (slot >= 0 && slot < stacks.size()) {
			stacks.set(slot, stack);
			onContentsChanged(slot);
		}
	}

	@Override
	public void setChanged() {
	}

	@Override
	public boolean stillValid(@NonNull Player player) {
		return true;
	}

	@Override
	public void clearContent() {
		for (int i = 0; i < stacks.size(); i++)
			stacks.set(i, ItemStack.EMPTY);
	}

	public CompoundTag serializeNBT(HolderLookup.Provider provider) {
		ListTag nbtTagList = new ListTag();
		for (int i = 0; i < stacks.size(); i++) {
			CompoundTag itemTag = new CompoundTag();
			itemTag.putInt("Slot", i);
			if (!stacks.get(i).isEmpty())
				itemTag.store("Item", ItemStack.CODEC, stacks.get(i));
			nbtTagList.add(itemTag);
		}
		CompoundTag nbt = new CompoundTag();
		nbt.put("Items", nbtTagList);
		nbt.putInt("Size", stacks.size());
		return nbt;
	}

	public void deserializeNBT(HolderLookup.Provider provider, CompoundTag nbt) {
		setSize(nbt.getIntOr("Size", stacks.size()));
		ListTag tagList = nbt.getListOrEmpty("Items");
		for (int i = 0; i < tagList.size(); i++) {
			CompoundTag itemTags = tagList.getCompoundOrEmpty(i);
			int slot = itemTags.getIntOr("Slot", 0);
			if (slot >= 0 && slot < stacks.size()) {
				itemTags.read("Item", ItemStack.CODEC).ifPresent(stack -> stacks.set(slot, stack));
			}
		}
	}

	public void setSize(int size) {
		stacks = NonNullList.withSize(size, ItemStack.EMPTY);
	}
}
