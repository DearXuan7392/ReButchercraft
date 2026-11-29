package com.lance5057.butchercraft;

import java.util.Set;

import com.lance5057.butchercraft.platform.Registrar;
import com.lance5057.butchercraft.platform.RegistrySupplier;
import com.lance5057.butchercraft.platform.Services;
import com.lance5057.butchercraft.workstations.butcherblock.ButcherBlockBlockEntity;
import com.lance5057.butchercraft.workstations.grinder.GrinderBlockEntity;
import com.lance5057.butchercraft.workstations.hook.MeatHookBlockEntity;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ButchercraftBlockEntities {
	public static final Registrar<BlockEntityType<?>> BLOCK_ENTITIES = new Registrar<>(Registries.BLOCK_ENTITY_TYPE);

	@SuppressWarnings("unchecked")
	public static final RegistrySupplier<BlockEntityType<MeatHookBlockEntity>> MEAT_HOOK = (RegistrySupplier<BlockEntityType<MeatHookBlockEntity>>) (RegistrySupplier<?>) BLOCK_ENTITIES
			.register("meat_hook", regKey -> Services.PLATFORM.createBlockEntityType(MeatHookBlockEntity::new,
					Set.of(ButchercraftBlocks.MEAT_HOOK.get())));

	@SuppressWarnings("unchecked")
	public static final RegistrySupplier<BlockEntityType<ButcherBlockBlockEntity>> BUTCHER_BLOCK = (RegistrySupplier<BlockEntityType<ButcherBlockBlockEntity>>) (RegistrySupplier<?>) BLOCK_ENTITIES
			.register("butcher_block", regKey -> Services.PLATFORM.createBlockEntityType(ButcherBlockBlockEntity::new,
					Set.of(ButchercraftBlocks.BUTCHER_BLOCK.get())));

	@SuppressWarnings("unchecked")
	public static final RegistrySupplier<BlockEntityType<GrinderBlockEntity>> GRINDER = (RegistrySupplier<BlockEntityType<GrinderBlockEntity>>) (RegistrySupplier<?>) BLOCK_ENTITIES
			.register("grinder", regKey -> Services.PLATFORM.createBlockEntityType(GrinderBlockEntity::new,
					Set.of(ButchercraftBlocks.GRINDER.get())));

}
