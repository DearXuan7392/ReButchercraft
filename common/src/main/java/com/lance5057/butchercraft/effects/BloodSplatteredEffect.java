package com.lance5057.butchercraft.effects;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class BloodSplatteredEffect extends SoapableMobEffect {

	public BloodSplatteredEffect() {
		super(MobEffectCategory.HARMFUL, 7995392);
	}

	@Override
	public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity pLivingEntity, int pAmplifier) {
		if (pLivingEntity.getRandom().nextInt() % 5 == 0)
			serverLevel.addParticle(ParticleTypes.FALLING_LAVA,
					pLivingEntity.position().x - 0.5f + serverLevel.getRandom().nextDouble(),
					pLivingEntity.position().y + 1.5f - serverLevel.getRandom().nextDouble(),
					pLivingEntity.position().z - 0.25f + serverLevel.getRandom().nextDouble() / 2, 0, 0, 0);
		return true;
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}
}
