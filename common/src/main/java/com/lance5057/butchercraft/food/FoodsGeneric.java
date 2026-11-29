package com.lance5057.butchercraft.food;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class FoodsGeneric {
	public static final FoodProperties BRAIN = (new FoodProperties.Builder()).nutrition(3).saturationModifier(0.1F)
			.build();
	public static final FoodProperties COOKED_BRAIN = (new FoodProperties.Builder()).nutrition(4).saturationModifier(0.2F)
			.build();
	public static final FoodProperties HEART = (new FoodProperties.Builder()).nutrition(3).saturationModifier(0.1F)
			.build();
	public static final FoodProperties COOKED_HEART = (new FoodProperties.Builder()).nutrition(6).saturationModifier(0.2F)
			.build();
	public static final FoodProperties KIDNEY = (new FoodProperties.Builder()).nutrition(1).saturationModifier(0.1F)
			.build();
	public static final FoodProperties COOKED_KIDNEY = (new FoodProperties.Builder()).nutrition(2).saturationModifier(0.2F)
			.build();
	public static final FoodProperties LIVER = (new FoodProperties.Builder()).nutrition(3).saturationModifier(0.2F)
			.build();
	public static final FoodProperties COOKED_LIVER = (new FoodProperties.Builder()).nutrition(6).saturationModifier(0.4F)
			.build();
	public static final FoodProperties LUNG = (new FoodProperties.Builder()).nutrition(4).saturationModifier(0.2F)
			.build();
	public static final FoodProperties COOKED_LUNG = (new FoodProperties.Builder()).nutrition(8).saturationModifier(0.4F)
			.build();
	public static final FoodProperties STOMACH = (new FoodProperties.Builder()).nutrition(2).saturationModifier(0.1F)
			.build();
	public static final FoodProperties COOKED_STOMACH = (new FoodProperties.Builder()).nutrition(4).saturationModifier(0.2F)
			.build();
	public static final FoodProperties TRIPE = (new FoodProperties.Builder()).nutrition(3).saturationModifier(0.1F)
			.build();
	public static final FoodProperties COOKED_TRIPE = (new FoodProperties.Builder()).nutrition(6).saturationModifier(0.2F)
			.build();
	public static final FoodProperties SAUSAGE = (new FoodProperties.Builder()).nutrition(3).saturationModifier(0.1F)
			.build();
	public static final FoodProperties COOKED_SAUSAGE = (new FoodProperties.Builder()).nutrition(6).saturationModifier(0.2F)
			.build();
	public static final FoodProperties COOKED_BLOOD_SAUSAGE = (new FoodProperties.Builder()).nutrition(7)
			.saturationModifier(0.4F).build();
	public static final FoodProperties EYEBALL = (new FoodProperties.Builder()).nutrition(1).saturationModifier(0.1F)
			.build();
	public static final FoodProperties COOKED_EYEBALL = (new FoodProperties.Builder()).nutrition(2).saturationModifier(0.2F)
			.build();
}
