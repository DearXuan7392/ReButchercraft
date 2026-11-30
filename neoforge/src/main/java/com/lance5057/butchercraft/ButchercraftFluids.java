package com.lance5057.butchercraft;

import com.lance5057.butchercraft.fluids.BloodFluidType;
import com.lance5057.butchercraft.fluids.FluidRegistration;
import com.lance5057.butchercraft.platform.Registrar;
import com.lance5057.butchercraft.platform.RegistrySupplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ButchercraftFluids {
	// FluidType 是 NeoForge 自有注册表, 不走 common 的 Registrar 桥, 直接用 DeferredRegister 由入口注册
	public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister
			.create(NeoForgeRegistries.Keys.FLUID_TYPES, Butchercraft.MOD_ID);
	public static final Registrar<Fluid> FLUIDS = new Registrar<Fluid>(Registries.FLUID);

	// 血液流体方块: 惰性解析流体, 血液流体在 FLUID 注册表先于 BLOCK 注册完成
	public static final RegistrySupplier<LiquidBlock> BLOOD_FLUID_BLOCK = ButchercraftBlocks.BLOCKS
			.register("blood_fluid_block", regKey -> new BloodLiquidBlock(
					BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).noCollision().strength(100.0F).noLootTable()
							.setId(regKey)));

	public static final RegistrySupplier<Item> BLOOD_FLUID_BUCKET = ButchercraftItems.ITEMS
			.register("blood_fluid_bucket",
					regKey -> new BucketItem(Fluids.EMPTY,
							new Item.Properties().setId(regKey).craftRemainder(Items.BUCKET).stacksTo(1)) {
						@Override
						public Fluid getContent() {
							return BLOOD.FLUID.get();
						}
					});

	public static FluidRegistration BLOOD = new FluidRegistration("blood",
			() -> new BloodFluidType(
					BloodFluidType.Properties.create().supportsBoating(true).canHydrate(false).canExtinguish(true)),
			ButchercraftFluids.BLOOD_FLUID_BLOCK, ButchercraftFluids.BLOOD_FLUID_BUCKET, FLUID_TYPES, FLUIDS);
}


// 26.1: LiquidBlock 构造器立即解析 Fluid, 用子类在首次访问时惰性取血流体
class BloodLiquidBlock extends LiquidBlock {
	public BloodLiquidBlock(BlockBehaviour.Properties properties) {
		super(net.minecraft.world.level.material.Fluids.WATER, properties);
	}

	public net.minecraft.world.level.material.FlowingFluid getFluid() {
		return (net.minecraft.world.level.material.FlowingFluid) ButchercraftFluids.BLOOD.FLUID.get();
	}
}
