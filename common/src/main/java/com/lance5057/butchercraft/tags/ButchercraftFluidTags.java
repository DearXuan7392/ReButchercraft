package com.lance5057.butchercraft.tags;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;

public class ButchercraftFluidTags {
	public static TagKey<Fluid> neoforgeFluidTag(String tag) {
		return TagKey.create(Registries.FLUID, Identifier.fromNamespaceAndPath("c", tag));
	}

	public static final TagKey<Fluid> BLOOD = neoforgeFluidTag("blood");

}
