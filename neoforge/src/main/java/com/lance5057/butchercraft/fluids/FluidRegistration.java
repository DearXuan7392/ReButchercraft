package com.lance5057.butchercraft.fluids;

import java.util.function.Supplier;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.BaseFlowingFluid.Flowing;
import net.neoforged.neoforge.fluids.BaseFlowingFluid.Source;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredRegister;

import com.lance5057.butchercraft.platform.Registrar;
import com.lance5057.butchercraft.platform.RegistrySupplier;

public class FluidRegistration {
	private BaseFlowingFluid.Properties properties(Supplier<? extends LiquidBlock> block,
			Supplier<? extends Item> bucket) {
		return new BaseFlowingFluid.Properties(TYPE, FLUID, FLUID_FLOWING).block(block).bucket(bucket);
	}

	public final Supplier<FluidType> TYPE;

	public final RegistrySupplier<Source> FLUID;
	public final RegistrySupplier<Flowing> FLUID_FLOWING;

	public FluidRegistration(String name, Supplier<? extends FluidType> fluid, Supplier<? extends LiquidBlock> block,
			Supplier<? extends Item> bucket, DeferredRegister<FluidType> FLUID_TYPES, Registrar<Fluid> FLUIDS) {
		TYPE = FLUID_TYPES.register(name + "_fluid", fluid);

		FLUID = FLUIDS.register(name + "_fluid", regKey -> new BaseFlowingFluid.Source(properties(block, bucket)));
		FLUID_FLOWING = FLUIDS.register(name + "_fluid_flowing",
				regKey -> new BaseFlowingFluid.Flowing(properties(block, bucket)));
	}
}
