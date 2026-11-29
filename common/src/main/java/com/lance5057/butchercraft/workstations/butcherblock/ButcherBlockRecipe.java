package com.lance5057.butchercraft.workstations.butcherblock;

import com.lance5057.butchercraft.ButchercraftRecipeSerializers;
import com.lance5057.butchercraft.ButchercraftRecipes;
import com.lance5057.butchercraft.workstations.bases.recipes.AnimatedRecipeItemUse;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

// 26.1: Recipe 接口适配 (assemble 单参, placementInfo, recipeBookCategory)
public record ButcherBlockRecipe(
		String group,
		Ingredient carcass,
		NonNullList<AnimatedRecipeItemUse> tools,
		NonNullList<Ingredient> jei
) implements Recipe<ButcherBlockContainer> {
	public static final RecipeBookCategory CATEGORY = new RecipeBookCategory();

	@Override
	public boolean matches(ButcherBlockContainer pContainer, Level pLevel) {
		return carcass.test(pContainer.getInsertedItem());
	}

	@Override
	public ItemStack assemble(ButcherBlockContainer pContainer) {
		return ItemStack.EMPTY;
	}

	@Override
	public boolean showNotification() {
		return true;
	}

	@Override
	public RecipeSerializer<ButcherBlockRecipe> getSerializer() {
		return ButchercraftRecipeSerializers.BUTCHER_BLOCK_SERIALIZER.get();
	}

	@Override
	public String group() {
		return group;
	}

	@Override
	public RecipeType<ButcherBlockRecipe> getType() {
		return ButchercraftRecipes.BUTCHER_BLOCK.get();
	}

	@Override
	public PlacementInfo placementInfo() {
		return PlacementInfo.create(carcass);
	}

	@Override
	public RecipeBookCategory recipeBookCategory() {
		return CATEGORY;
	}
}
