package com.lance5057.butchercraft.items;

import java.util.function.Consumer;

import com.lance5057.butchercraft.ButchercraftMobEffects;
import com.lance5057.butchercraft.armor.ApronItem;
import com.lance5057.butchercraft.armor.BootsItem;
import com.lance5057.butchercraft.platform.Services;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TypedEntityData;
import net.minecraft.world.level.Level;

import java.util.function.Consumer;

public class CarcassItem extends Item {

	public CarcassItem(Properties pProperties) {
		super(pProperties);
	}

	@Override
	public void inventoryTick(ItemStack pStack, ServerLevel pLevel, Entity pEntity, EquipmentSlot slot) {
		if (pLevel.getRandom().nextInt() % Services.PLATFORM.carcassEffectChance() == 0)
			if (pEntity instanceof Player p) {
				ItemStack boots = p.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET);
				if (boots.getItem() instanceof BootsItem)
					boots.hurtAndBreak(1, p, EquipmentSlot.FEET);
				else
					p.addEffect(new MobEffectInstance(ButchercraftMobEffects.BLOODTRAIL.asHolder(), 3600, 0, false, false, true));

				ItemStack apron = p.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.LEGS);
				if (apron.getItem() instanceof ApronItem)
					apron.hurtAndBreak(1, p, EquipmentSlot.LEGS);
				else
					p.addEffect(new MobEffectInstance(ButchercraftMobEffects.BLOODY.asHolder(), 3600, 0, false, false, true));
			}
	}

	@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
			Consumer<Component> tooltipComponents, TooltipFlag tooltipFlag) {
		TypedEntityData<EntityType<?>> ted = stack.get(DataComponents.ENTITY_DATA);
		if (ted != null) {
			EntityType<?> type = ted.type();
			tooltipComponents
					.accept(Component.literal("").append(type.getDescriptionId()).withStyle(ChatFormatting.DARK_PURPLE));
		}
	}
}
