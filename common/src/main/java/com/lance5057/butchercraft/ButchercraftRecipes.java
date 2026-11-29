package com.lance5057.butchercraft;

import com.lance5057.butchercraft.workstations.butcherblock.ButcherBlockRecipe;
import com.lance5057.butchercraft.workstations.grinder.GrinderRecipe;
import com.lance5057.butchercraft.workstations.hook.HookRecipe;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;
import com.lance5057.butchercraft.platform.Registrar;
import com.lance5057.butchercraft.platform.RegistrySupplier;

public class ButchercraftRecipes {
	public static final Registrar<RecipeType<?>> RECIPE_TYPES = new Registrar<>(Registries.RECIPE_TYPE);
	public static final RegistrySupplier<RecipeType<HookRecipe>> HOOK = createRecipeType("meat_hook");

	public static final RegistrySupplier<RecipeType<ButcherBlockRecipe>> BUTCHER_BLOCK = createRecipeType(
			"butcher_block");

	public static final RegistrySupplier<RecipeType<GrinderRecipe>> GRINDER = createRecipeType("grinder");

	private static <T extends Recipe<?>> RegistrySupplier<RecipeType<T>> createRecipeType(String name) {
		return RECIPE_TYPES.register(name, regKey -> new RecipeType<T>() {
			@Override()
			public String toString() {
				return name;
			}
		});
	}

}
