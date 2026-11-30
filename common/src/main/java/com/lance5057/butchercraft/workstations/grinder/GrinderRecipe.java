package com.lance5057.butchercraft.workstations.grinder;

import java.util.List;

import com.lance5057.butchercraft.ButchercraftRecipeSerializers;
import com.lance5057.butchercraft.ButchercraftRecipes;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

// 26.1: Recipe 接口适配 (assemble 单参, placementInfo, recipeBookCategory)
// result 以 id/count 存储: 配方 JSON 在物品组件绑定前解析, ItemStack 构造延迟到运行时 (见 result())
public record GrinderRecipe(
		String group,
		Ingredient ingredient,
		int count,
		Ingredient attachment,
		ResultSpec resultSpec,
		int grinds
) implements Recipe<GrinderContainer> {
	public static final RecipeBookCategory CATEGORY = new RecipeBookCategory();

	public ItemStack result() {
		return new ItemStack(BuiltInRegistries.ITEM.getValue(resultSpec.id()), resultSpec.count());
	}

	@Override
	public boolean matches(GrinderContainer pContainer, Level pLevel) {
		return ingredient.test(pContainer.getInsertedItem()) && attachment.test(pContainer.getAttachment());
	}

	@Override
	public RecipeSerializer<GrinderRecipe> getSerializer() {
		return ButchercraftRecipeSerializers.GRINDER_SERIALIZER.get();
	}

	@Override
	public RecipeType<GrinderRecipe> getType() {
		return ButchercraftRecipes.GRINDER.get();
	}

	@Override
	public ItemStack assemble(GrinderContainer pContainer) {
		return this.result();
	}

	@Override
	public boolean showNotification() {
		return true;
	}

	@Override
	public String group() {
		return group;
	}

	@Override
	public PlacementInfo placementInfo() {
		return PlacementInfo.create(List.of(ingredient, attachment));
	}

	@Override
	public RecipeBookCategory recipeBookCategory() {
		return CATEGORY;
	}
}
