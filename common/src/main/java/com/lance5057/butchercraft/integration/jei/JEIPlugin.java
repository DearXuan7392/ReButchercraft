package com.lance5057.butchercraft.integration.jei;

import org.jetbrains.annotations.NotNull;

import com.lance5057.butchercraft.Butchercraft;
import com.lance5057.butchercraft.ButchercraftItems;
import com.lance5057.butchercraft.ButchercraftRecipes;
import com.lance5057.butchercraft.integration.jei.categories.ButcherBlockRecipeCategory;
import com.lance5057.butchercraft.integration.jei.categories.GrinderRecipeCategory;
import com.lance5057.butchercraft.integration.jei.categories.MeatHookRecipeCategory;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;

@JeiPlugin
public class JEIPlugin implements IModPlugin {
	private static final Identifier ID = Identifier.fromNamespaceAndPath(Butchercraft.MOD_ID, "main");

	@Override
	public Identifier getPluginUid() {
		return ID;
	}

	@Override
	public void registerCategories(IRecipeCategoryRegistration registry) {
		registry.addRecipeCategories(new GrinderRecipeCategory(registry.getJeiHelpers().getGuiHelper()),
				new ButcherBlockRecipeCategory(registry.getJeiHelpers().getGuiHelper()),
				new MeatHookRecipeCategory(registry.getJeiHelpers().getGuiHelper()));

	}

	// TODO: 26.1 配方数据不再全量同步到客户端, JEI 配方列表需迁移到 RecipeDisplay 同步体系后恢复
	@Override
	public void registerRecipes(@NotNull IRecipeRegistration registry) {
	}

	@Override
	public void registerRecipeCatalysts(IRecipeCatalystRegistration registry) {
		registry.addCraftingStation(ButcherBlockRecipeCategory.TYPE,
				new ItemStack(ButchercraftItems.BUTCHER_BLOCK_BLOCK_ITEM.get()));
		registry.addCraftingStation(MeatHookRecipeCategory.TYPE, new ItemStack(ButchercraftItems.HOOK_BLOCK_ITEM.get()));
		registry.addCraftingStation(GrinderRecipeCategory.TYPE,
				new ItemStack(ButchercraftItems.GRINDER_BLOCK_ITEM.get()));
	}
}
