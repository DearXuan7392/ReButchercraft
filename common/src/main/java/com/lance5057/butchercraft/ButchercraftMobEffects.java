package com.lance5057.butchercraft;

import net.minecraft.world.effect.MobEffect;

import com.lance5057.butchercraft.effects.BloodLustEffect;
import com.lance5057.butchercraft.effects.BloodSplatteredEffect;
import com.lance5057.butchercraft.effects.BloodTrailEffect;
import com.lance5057.butchercraft.effects.DirtyHandsEffect;
import com.lance5057.butchercraft.effects.PungentReekEffect;

import net.minecraft.core.registries.Registries;

import com.lance5057.butchercraft.platform.Registrar;
import com.lance5057.butchercraft.platform.RegistrySupplier;

import java.util.List;

public class ButchercraftMobEffects {
	private static final Registrar<MobEffect> EFFECTS = new Registrar<>(Registries.MOB_EFFECT);

	public static final RegistrySupplier<BloodSplatteredEffect> BLOODY = EFFECTS.register("blood_splatter",
			regKey -> new BloodSplatteredEffect());
	public static final RegistrySupplier<PungentReekEffect> STINKY = EFFECTS.register("pungent_reek",
			regKey -> new PungentReekEffect());
	public static final RegistrySupplier<BloodTrailEffect> BLOODTRAIL = EFFECTS.register("blood_trail",
			regKey -> new BloodTrailEffect());
	public static final RegistrySupplier<DirtyHandsEffect> DIRTY = EFFECTS.register("dirty_hands",
			regKey -> new DirtyHandsEffect());
	public static final RegistrySupplier<BloodLustEffect> BLOODLUST = EFFECTS.register("blood_lust",
			regKey -> new BloodLustEffect());

	/** 可被肥皂清洗的效果列表, 替代原 NeoForge EffectCure 系统. */
	public static List<RegistrySupplier<? extends MobEffect>> soapable() {
		return List.of(BLOODY, STINKY, DIRTY, BLOODTRAIL);
	}
}
