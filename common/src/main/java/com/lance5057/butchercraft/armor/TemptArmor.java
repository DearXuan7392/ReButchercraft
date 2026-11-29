package com.lance5057.butchercraft.armor;

import net.minecraft.world.item.Item;

// 26.1 移除了 ArmorItem, 盔甲物品直接继承 Item, 属性由 Item.Properties.humanoidArmor 提供
public abstract class TemptArmor extends Item {

	public TemptArmor(Properties pProperties) {
		super(pProperties);
	}
}
