package com.lance5057.butchercraft.items;

import java.util.List;

import com.lance5057.butchercraft.platform.RegistrySupplier;

import com.lance5057.butchercraft.ButchercraftMobEffects;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;

public class SoapItem extends Item {

	public SoapItem(Properties pProperties) {
		super(pProperties);
	}

	@Override
	public ItemStack finishUsingItem(ItemStack pStack, Level pLevel, LivingEntity pEntityLiving) {
		if (!pLevel.isClientSide()) {
			// 26.1 原版没有 EffectCure 系统, 直接移除本模组可清洗的效果
			for (RegistrySupplier<? extends MobEffect> effect : ButchercraftMobEffects.soapable()) {
				pEntityLiving.removeEffect(effect.asHolder());
			}
		}
		if (pEntityLiving instanceof ServerPlayer serverplayer) {
			pStack.hurtAndBreak(1, (ServerLevel) pLevel, serverplayer, r -> {
			});
		}

		return pStack;
	}

	@Override
	public int getUseDuration(ItemStack stack, LivingEntity entity) {
		return 32;
	}

	@Override
	public ItemUseAnimation getUseAnimation(ItemStack pStack) {
		return ItemUseAnimation.NONE;
	}

	@Override
	public InteractionResult use(Level pLevel, Player pPlayer, InteractionHand pHand) {
		pLevel.addParticle(ParticleTypes.BUBBLE_POP, pPlayer.getX() + 0.25f + pLevel.getRandom().nextDouble() / 2,
				pPlayer.getY() + 0.5f + pLevel.getRandom().nextDouble(),
				pPlayer.getZ() + 0.25f + pLevel.getRandom().nextDouble() / 2, 0, 0, 0);
		return ItemUtils.startUsingInstantly(pLevel, pPlayer, pHand);
	}
}
