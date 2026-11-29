package com.lance5057.butchercraft;

import com.lance5057.butchercraft.workstations.butcherblock.ButcherBlockRecipe;
import com.lance5057.butchercraft.workstations.butcherblock.ButcherBlockSerializer;
import com.lance5057.butchercraft.workstations.grinder.GrinderRecipe;
import com.lance5057.butchercraft.workstations.grinder.GrinderRecipeSerializer;
import com.lance5057.butchercraft.workstations.hook.HookRecipe;
import com.lance5057.butchercraft.workstations.hook.HookRecipeSerializer;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import com.lance5057.butchercraft.platform.Registrar;
import com.lance5057.butchercraft.platform.RegistrySupplier;

public class ButchercraftRecipeSerializers {
	public static final Registrar<RecipeSerializer<?>> RECIPE_SERIALIZERS = new Registrar<>(Registries.RECIPE_SERIALIZER);

	public static final RegistrySupplier<RecipeSerializer<HookRecipe>> HOOK_SERIALIZER = RECIPE_SERIALIZERS
			.register("meat_hook", regKey -> new RecipeSerializer<>(HookRecipeSerializer.CODEC, HookRecipeSerializer.STREAM_CODEC));

	public static final RegistrySupplier<RecipeSerializer<ButcherBlockRecipe>> BUTCHER_BLOCK_SERIALIZER = RECIPE_SERIALIZERS
			.register("butcher_block", regKey -> new RecipeSerializer<>(ButcherBlockSerializer.CODEC, ButcherBlockSerializer.STREAM_CODEC));

	public static final RegistrySupplier<RecipeSerializer<GrinderRecipe>> GRINDER_SERIALIZER = RECIPE_SERIALIZERS
			.register("grinder", regKey -> new RecipeSerializer<>(GrinderRecipeSerializer.CODEC, GrinderRecipeSerializer.STREAM_CODEC));

}
