package com.lance5057.butchercraft.effects;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

// 可被肥皂清洗的效果. 26.1 原版没有 EffectCure 系统,
// 清洗逻辑在 SoapItem 中直接移除 ButchercraftMobEffects.SOAPABLE 列表中的效果.
public class SoapableMobEffect extends MobEffect {

	protected SoapableMobEffect(MobEffectCategory pCategory, int pColor) {
		super(pCategory, pColor);
	}
}
