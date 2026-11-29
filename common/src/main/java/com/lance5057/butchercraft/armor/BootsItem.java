package com.lance5057.butchercraft.armor;

import net.minecraft.world.item.Item;

// 26.1 移除了 ArmorItem, 盔甲物品直接继承 Item, 属性由 Item.Properties.humanoidArmor 提供
import com.lance5057.butchercraft.ButchercraftMobEffects;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class BootsItem extends Item {
	public BootsItem(Properties pProperties) {
		super(pProperties);
	}

	@Override
	public void inventoryTick(ItemStack stack, ServerLevel level, Entity entity, EquipmentSlot slot) {
		super.inventoryTick(stack, level, entity, slot);
		if (entity instanceof LivingEntity living) {
			if (living.hasEffect(ButchercraftMobEffects.BLOODTRAIL.asHolder()))
				living.removeEffect(ButchercraftMobEffects.BLOODTRAIL.asHolder());
		}
	}
}
