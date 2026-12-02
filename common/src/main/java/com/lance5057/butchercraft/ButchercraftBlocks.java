package com.lance5057.butchercraft;

import com.lance5057.butchercraft.blocks.AnimalHeadBlock;
import com.lance5057.butchercraft.blocks.AnimalWallHeadBlock;
import com.lance5057.butchercraft.blocks.HideBlock;
import com.lance5057.butchercraft.blocks.TaxidermyBlock;
import com.lance5057.butchercraft.workstations.butcherblock.ButcherBlockBlock;
import com.lance5057.butchercraft.workstations.grinder.GrinderBlock;
import com.lance5057.butchercraft.workstations.hook.MeatHookBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.WallSkullBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import com.lance5057.butchercraft.platform.Registrar;
import com.lance5057.butchercraft.platform.RegistrySupplier;

public class ButchercraftBlocks {

	public static final Registrar<Block> BLOCKS = new Registrar<>(Registries.BLOCK);

	public static final RegistrySupplier<MeatHookBlock> MEAT_HOOK = BLOCKS.register("meat_hook",
			regKey -> new MeatHookBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(3, 4).noOcclusion()
					.setId(regKey)));

	public static final RegistrySupplier<ButcherBlockBlock> BUTCHER_BLOCK = BLOCKS.register("butcher_block",
			regKey -> new ButcherBlockBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(3, 4).noOcclusion()
					.setId(regKey)));

	public static final RegistrySupplier<GrinderBlock> GRINDER = BLOCKS.register("grinder",
			regKey -> new GrinderBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(3, 4).noOcclusion()
					.setId(regKey)));

	public static final RegistrySupplier<Block> BEEF_BLOCK = BLOCKS.register("beef_block", regKey -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SPONGE).mapColor(MapColor.COLOR_RED)
					.sound(SoundType.SLIME_BLOCK).setId(regKey)));
	public static final RegistrySupplier<Block> COOKED_BEEF_BLOCK = BLOCKS.register("cooked_beef_block", regKey -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SPONGE).mapColor(MapColor.COLOR_BROWN)
					.sound(SoundType.SLIME_BLOCK).setId(regKey)));

	public static final RegistrySupplier<Block> PORK_BLOCK = BLOCKS.register("pork_block", regKey -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SPONGE).mapColor(MapColor.COLOR_RED)
					.sound(SoundType.SLIME_BLOCK).setId(regKey)));
	public static final RegistrySupplier<Block> COOKED_PORK_BLOCK = BLOCKS.register("cooked_pork_block", regKey -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SPONGE).mapColor(MapColor.COLOR_BROWN)
					.sound(SoundType.SLIME_BLOCK).setId(regKey)));

	public static final RegistrySupplier<Block> MUTTON_BLOCK = BLOCKS.register("mutton_block", regKey -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SPONGE).mapColor(MapColor.COLOR_RED)
					.sound(SoundType.SLIME_BLOCK).setId(regKey)));
	public static final RegistrySupplier<Block> COOKED_MUTTON_BLOCK = BLOCKS.register("cooked_mutton_block", regKey -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SPONGE).mapColor(MapColor.COLOR_BROWN)
					.sound(SoundType.SLIME_BLOCK).setId(regKey)));

	public static final RegistrySupplier<Block> GOAT_BLOCK = BLOCKS.register("goat_block", regKey -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SPONGE).mapColor(MapColor.COLOR_RED)
					.sound(SoundType.SLIME_BLOCK).setId(regKey)));
	public static final RegistrySupplier<Block> COOKED_GOAT_BLOCK = BLOCKS.register("cooked_goat_block", regKey -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SPONGE).mapColor(MapColor.COLOR_BROWN)
					.sound(SoundType.SLIME_BLOCK).setId(regKey)));

	public static final RegistrySupplier<Block> RABBIT_BLOCK = BLOCKS.register("rabbit_block", regKey -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SPONGE).mapColor(MapColor.COLOR_RED)
					.sound(SoundType.SLIME_BLOCK).setId(regKey)));
	public static final RegistrySupplier<Block> COOKED_RABBIT_BLOCK = BLOCKS.register("cooked_rabbit_block", regKey -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SPONGE).mapColor(MapColor.COLOR_BROWN)
					.sound(SoundType.SLIME_BLOCK).setId(regKey)));

	public static final RegistrySupplier<Block> CHICKEN_BLOCK = BLOCKS.register("chicken_block", regKey -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SPONGE).mapColor(MapColor.COLOR_RED)
					.sound(SoundType.SLIME_BLOCK).setId(regKey)));
	public static final RegistrySupplier<Block> COOKED_CHICKEN_BLOCK = BLOCKS.register("cooked_chicken_block", regKey -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SPONGE).mapColor(MapColor.COLOR_BROWN)
					.sound(SoundType.SLIME_BLOCK).setId(regKey)));

	public static final RegistrySupplier<RotatedPillarBlock> SAUSAGE_BLOCK = BLOCKS.register("sausage_block", regKey -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPONGE)
					.mapColor(MapColor.COLOR_RED).sound(SoundType.SLIME_BLOCK).setId(regKey)));
	public static final RegistrySupplier<RotatedPillarBlock> COOKED_SAUSAGE_BLOCK = BLOCKS.register("cooked_sausage_block", regKey -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPONGE)
					.mapColor(MapColor.COLOR_BROWN).sound(SoundType.SLIME_BLOCK).setId(regKey)));

	public static final RegistrySupplier<RotatedPillarBlock> BLOOD_SAUSAGE_BLOCK = BLOCKS.register("blood_sausage_block", regKey -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPONGE)
					.mapColor(MapColor.COLOR_RED).sound(SoundType.SLIME_BLOCK).setId(regKey)));
	public static final RegistrySupplier<RotatedPillarBlock> COOKED_BLOOD_SAUSAGE_BLOCK = BLOCKS
			.register("cooked_blood_sausage_block", regKey -> new RotatedPillarBlock(BlockBehaviour.Properties
					.ofFullCopy(Blocks.SPONGE).mapColor(MapColor.COLOR_BROWN).sound(SoundType.SLIME_BLOCK).setId(regKey)));

	public static final RegistrySupplier<HideBlock> COW_HIDE_CARPET = BLOCKS.register("cow_hide_carpet", regKey -> new HideBlock(
					BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)).mapColor(MapColor.COLOR_BROWN).setId(regKey)));
	public static final RegistrySupplier<HideBlock> PIG_HIDE_CARPET = BLOCKS.register("pig_hide_carpet", regKey -> new HideBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)).mapColor(MapColor.COLOR_PINK).setId(regKey)));
	public static final RegistrySupplier<HideBlock> SHEEP_HIDE_CARPET = BLOCKS.register("sheep_hide_carpet", regKey -> new HideBlock(
					BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)).mapColor(MapColor.TERRACOTTA_WHITE).setId(regKey)));
	public static final RegistrySupplier<HideBlock> GOAT_HIDE_CARPET = BLOCKS.register("goat_hide_carpet", regKey -> new HideBlock(
					BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE)).mapColor(MapColor.TERRACOTTA_WHITE).setId(regKey)));

	public static final RegistrySupplier<TaxidermyBlock> TAXIDERMY_COW_BLOCK = BLOCKS.register("taxidermy_cow_block", regKey -> new TaxidermyBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.BLACK)).noOcclusion().setId(regKey)) {
				@Override
				public VoxelShape getShape(BlockState p_152917_, BlockGetter p_152918_, BlockPos p_152919_,
										   CollisionContext p_152920_) {
					if (p_152917_.getValue(FACING) == Direction.EAST || p_152917_.getValue(FACING) == Direction.WEST)
						return Block.box(0.0D, 0.0D, 2.0D, 16.0D, 16.0D, 14.0D);
					return Block.box(2.0D, 0.0D, 0.0D, 14.0D, 16.0D, 16.0D);
				}
			});
	public static final RegistrySupplier<TaxidermyBlock> TAXIDERMY_PIG_BLOCK = BLOCKS.register("taxidermy_pig_block", regKey -> new TaxidermyBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.BLACK)).noOcclusion().setId(regKey)) {
				@Override
				public VoxelShape getShape(BlockState p_152917_, BlockGetter p_152918_, BlockPos p_152919_,
										   CollisionContext p_152920_) {
					if (p_152917_.getValue(FACING) == Direction.EAST)
						return Block.box(0.0D, 0.0D, 3.0D, 15.0D, 14.0D, 13.0D);
					if (p_152917_.getValue(FACING) == Direction.WEST)
						return Block.box(1.0D, 0.0D, 3.0D, 16.0D, 14.0D, 13.0D);
					if (p_152917_.getValue(FACING) == Direction.NORTH)
						return Block.box(3.0D, 0.0D, 1.0D, 13.0D, 14.0D, 16.0D);
					return Block.box(3.0D, 0.0D, 0.0D, 13.0D, 14.0D, 15.0D);
				}
			});
	public static final RegistrySupplier<TaxidermyBlock> TAXIDERMY_SHEEP_BLOCK = BLOCKS.register("taxidermy_sheep_block", regKey -> new TaxidermyBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.BLACK)).noOcclusion().setId(regKey)) {
				@Override
				public VoxelShape getShape(BlockState p_152917_, BlockGetter p_152918_, BlockPos p_152919_,
										   CollisionContext p_152920_) {
					if (p_152917_.getValue(FACING) == Direction.EAST)
						return Block.box(0.0D, 0.0D, 3.0D, 15.0D, 16.0D, 13.0D);
					if (p_152917_.getValue(FACING) == Direction.WEST)
						return Block.box(1.0D, 0.0D, 3.0D, 16.0D, 16.0D, 13.0D);
					if (p_152917_.getValue(FACING) == Direction.NORTH)
						return Block.box(3.0D, 0.0D, 1.0D, 13.0D, 16.0D, 16.0D);
					return Block.box(3.0D, 0.0D, 0.0D, 13.0D, 16.0D, 15.0D);
				}
			});
	public static final RegistrySupplier<TaxidermyBlock> TAXIDERMY_GOAT_BLOCK = BLOCKS.register("taxidermy_goat_block", regKey -> new TaxidermyBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.BLACK)).noOcclusion().setId(regKey)) {
				@Override
				public VoxelShape getShape(BlockState p_152917_, BlockGetter p_152918_, BlockPos p_152919_,
										   CollisionContext p_152920_) {
					if (p_152917_.getValue(FACING) == Direction.EAST)
						return Block.box(0.0D, 0.0D, 2.0D, 14.0D, 16.0D, 13.0D);
					if (p_152917_.getValue(FACING) == Direction.WEST)
						return Block.box(2.0D, 0.0D, 3.0D, 16.0D, 16.0D, 14.0D);
					if (p_152917_.getValue(FACING) == Direction.NORTH)
						return Block.box(2.0D, 0.0D, 2.0D, 13.0D, 16.0D, 16.0D);
					return Block.box(3.0D, 0.0D, 0.0D, 14.0D, 16.0D, 14.0D);
				}
			});
	public static final RegistrySupplier<TaxidermyBlock> TAXIDERMY_CHICKEN_BLOCK = BLOCKS
			.register("taxidermy_chicken_block", regKey -> new TaxidermyBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.BLACK)).noOcclusion().setId(regKey)) {
				@Override
				public VoxelShape getShape(BlockState p_152917_, BlockGetter p_152918_, BlockPos p_152919_,
										   CollisionContext p_152920_) {
					if (p_152917_.getValue(FACING) == Direction.EAST)
						return Block.box(3.0D, 0.0D, 4.0D, 11.0D, 9.0D, 12.0D);
					if (p_152917_.getValue(FACING) == Direction.WEST)
						return Block.box(5.0D, 0.0D, 4.0D, 13.0D, 9.0D, 12.0D);
					if (p_152917_.getValue(FACING) == Direction.NORTH)
						return Block.box(4.0D, 0.0D, 5.0D, 12.0D, 9.0D, 13.0D);
					return Block.box(4.0D, 0.0D, 3.0D, 12.0D, 9.0D, 11.0D);
				}
			});

	public static final RegistrySupplier<TaxidermyBlock> TAXIDERMY_BLACK_RABBIT_BLOCK = BLOCKS
			.register("taxidermy_black_rabbit_block", regKey -> new TaxidermyBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.BLACK)).noOcclusion().setId(regKey)) {
				@Override
				public VoxelShape getShape(BlockState p_152917_, BlockGetter p_152918_, BlockPos p_152919_,
										   CollisionContext p_152920_) {
					if (p_152917_.getValue(FACING) == Direction.EAST)
						return Block.box(3.0D, 0.0D, 6.0D, 9.5D, 7.5D, 10.0D);
					if (p_152917_.getValue(FACING) == Direction.WEST)
						return Block.box(6.5D, 0.0D, 6.0D, 13.0D, 7.5D, 10.0D);
					if (p_152917_.getValue(FACING) == Direction.NORTH)
						return Block.box(6.0D, 0.0D, 6.5D, 10.0D, 7.5D, 13.0D);
					return Block.box(6.0D, 0.0D, 3.0D, 10.0D, 7.5D, 9.5D);
				}
			});
	public static final RegistrySupplier<TaxidermyBlock> TAXIDERMY_BROWN_RABBIT_BLOCK = BLOCKS
			.register("taxidermy_brown_rabbit_block", regKey -> new TaxidermyBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.BLACK)).noOcclusion().setId(regKey)) {
				@Override
				public VoxelShape getShape(BlockState p_152917_, BlockGetter p_152918_, BlockPos p_152919_,
										   CollisionContext p_152920_) {
					if (p_152917_.getValue(FACING) == Direction.EAST)
						return Block.box(3.0D, 0.0D, 6.0D, 9.5D, 7.5D, 10.0D);
					if (p_152917_.getValue(FACING) == Direction.WEST)
						return Block.box(6.5D, 0.0D, 6.0D, 13.0D, 7.5D, 10.0D);
					if (p_152917_.getValue(FACING) == Direction.NORTH)
						return Block.box(6.0D, 0.0D, 6.5D, 10.0D, 7.5D, 13.0D);
					return Block.box(6.0D, 0.0D, 3.0D, 10.0D, 7.5D, 9.5D);
				}
			});
	public static final RegistrySupplier<TaxidermyBlock> TAXIDERMY_WHITE_RABBIT_BLOCK = BLOCKS
			.register("taxidermy_white_rabbit_block", regKey -> new TaxidermyBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.BLACK)).noOcclusion().setId(regKey)) {
				@Override
				public VoxelShape getShape(BlockState p_152917_, BlockGetter p_152918_, BlockPos p_152919_,
										   CollisionContext p_152920_) {
					if (p_152917_.getValue(FACING) == Direction.EAST)
						return Block.box(3.0D, 0.0D, 6.0D, 9.5D, 7.5D, 10.0D);
					if (p_152917_.getValue(FACING) == Direction.WEST)
						return Block.box(6.5D, 0.0D, 6.0D, 13.0D, 7.5D, 10.0D);
					if (p_152917_.getValue(FACING) == Direction.NORTH)
						return Block.box(6.0D, 0.0D, 6.5D, 10.0D, 7.5D, 13.0D);
					return Block.box(6.0D, 0.0D, 3.0D, 10.0D, 7.5D, 9.5D);
				}
			});
	public static final RegistrySupplier<TaxidermyBlock> TAXIDERMY_GOLD_RABBIT_BLOCK = BLOCKS
			.register("taxidermy_gold_rabbit_block", regKey -> new TaxidermyBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.BLACK)).noOcclusion().setId(regKey)) {
				@Override
				public VoxelShape getShape(BlockState p_152917_, BlockGetter p_152918_, BlockPos p_152919_,
										   CollisionContext p_152920_) {
					if (p_152917_.getValue(FACING) == Direction.EAST)
						return Block.box(3.0D, 0.0D, 6.0D, 9.5D, 7.5D, 10.0D);
					if (p_152917_.getValue(FACING) == Direction.WEST)
						return Block.box(6.5D, 0.0D, 6.0D, 13.0D, 7.5D, 10.0D);
					if (p_152917_.getValue(FACING) == Direction.NORTH)
						return Block.box(6.0D, 0.0D, 6.5D, 10.0D, 7.5D, 13.0D);
					return Block.box(6.0D, 0.0D, 3.0D, 10.0D, 7.5D, 9.5D);
				}
			});
	public static final RegistrySupplier<TaxidermyBlock> TAXIDERMY_SPLOTCHED_RABBIT_BLOCK = BLOCKS
			.register("taxidermy_splotched_rabbit_block", regKey -> new TaxidermyBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.BLACK)).noOcclusion().setId(regKey)) {
				@Override
				public VoxelShape getShape(BlockState p_152917_, BlockGetter p_152918_, BlockPos p_152919_,
										   CollisionContext p_152920_) {
					if (p_152917_.getValue(FACING) == Direction.EAST)
						return Block.box(3.0D, 0.0D, 6.0D, 9.5D, 7.5D, 10.0D);
					if (p_152917_.getValue(FACING) == Direction.WEST)
						return Block.box(6.5D, 0.0D, 6.0D, 13.0D, 7.5D, 10.0D);
					if (p_152917_.getValue(FACING) == Direction.NORTH)
						return Block.box(6.0D, 0.0D, 6.5D, 10.0D, 7.5D, 13.0D);
					return Block.box(6.0D, 0.0D, 3.0D, 10.0D, 7.5D, 9.5D);
				}
			});
	public static final RegistrySupplier<TaxidermyBlock> TAXIDERMY_SALT_RABBIT_BLOCK = BLOCKS
			.register("taxidermy_salt_rabbit_block", regKey -> new TaxidermyBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.BLACK)).noOcclusion().setId(regKey)) {
				@Override
				public VoxelShape getShape(BlockState p_152917_, BlockGetter p_152918_, BlockPos p_152919_,
										   CollisionContext p_152920_) {
					if (p_152917_.getValue(FACING) == Direction.EAST)
						return Block.box(3.0D, 0.0D, 6.0D, 9.5D, 7.5D, 10.0D);
					if (p_152917_.getValue(FACING) == Direction.WEST)
						return Block.box(6.5D, 0.0D, 6.0D, 13.0D, 7.5D, 10.0D);
					if (p_152917_.getValue(FACING) == Direction.NORTH)
						return Block.box(6.0D, 0.0D, 6.5D, 10.0D, 7.5D, 13.0D);
					return Block.box(6.0D, 0.0D, 3.0D, 10.0D, 7.5D, 9.5D);
				}
			});

	// BLOOD_FLUID_BLOCK 已移至 neoforge 端 ButchercraftFluids (依赖 NeoForge 流体体系)

	public static final RegistrySupplier<AnimalHeadBlock> COW_HEAD = BLOCKS.register("cow_head", regKey -> new AnimalHeadBlock(AnimalHeadBlock.Types.COW,
					BlockBehaviour.Properties.ofFullCopy(Blocks.PLAYER_HEAD).strength(1.0F).setId(regKey)));
	public static final RegistrySupplier<WallSkullBlock> COW_HEAD_WALL = BLOCKS.register("cow_head_wall", regKey -> new AnimalWallHeadBlock(AnimalHeadBlock.Types.COW,
					BlockBehaviour.Properties.ofFullCopy(Blocks.PLAYER_WALL_HEAD).strength(1.0F).setId(regKey)));

	public static final RegistrySupplier<AnimalHeadBlock> COW_SKULL_HEAD = BLOCKS.register("cow_skull_head", regKey -> new AnimalHeadBlock(AnimalHeadBlock.Types.COW_SKULL,
					BlockBehaviour.Properties.ofFullCopy(Blocks.SKELETON_SKULL).strength(1.0F).setId(regKey)));
	public static final RegistrySupplier<WallSkullBlock> COW_SKULL_HEAD_WALL = BLOCKS.register("cow_skull_head_wall", regKey -> new AnimalWallHeadBlock(AnimalHeadBlock.Types.COW_SKULL, BlockBehaviour.Properties
					.ofFullCopy(Blocks.SKELETON_WALL_SKULL).strength(1.0F).setId(regKey)));

	public static final RegistrySupplier<AnimalHeadBlock> CHICKEN_HEAD = BLOCKS.register("chicken_head", regKey -> new AnimalHeadBlock(AnimalHeadBlock.Types.CHICKEN,
					BlockBehaviour.Properties.ofFullCopy(Blocks.PLAYER_HEAD).strength(1.0F).setId(regKey)));
	public static final RegistrySupplier<WallSkullBlock> CHICKEN_HEAD_WALL = BLOCKS.register("chicken_head_wall", regKey -> new AnimalWallHeadBlock(AnimalHeadBlock.Types.CHICKEN, BlockBehaviour.Properties
					.ofFullCopy(Blocks.PLAYER_WALL_HEAD).strength(1.0F).setId(regKey)));

	public static final RegistrySupplier<AnimalHeadBlock> CHICKEN_SKULL_HEAD = BLOCKS.register("chicken_skull_head", regKey -> new AnimalHeadBlock(AnimalHeadBlock.Types.CHICKEN_SKULL,
					BlockBehaviour.Properties.ofFullCopy(Blocks.SKELETON_SKULL).strength(1.0F).setId(regKey)));
	public static final RegistrySupplier<WallSkullBlock> CHICKEN_SKULL_HEAD_WALL = BLOCKS.register("chicken_skull_head_wall", regKey -> new AnimalWallHeadBlock(AnimalHeadBlock.Types.CHICKEN_SKULL, BlockBehaviour.Properties
					.ofFullCopy(Blocks.SKELETON_WALL_SKULL).strength(1.0F).setId(regKey)));

	public static final RegistrySupplier<AnimalHeadBlock> GOAT_HEAD = BLOCKS.register("goat_head", regKey -> new AnimalHeadBlock(AnimalHeadBlock.Types.GOAT,
					BlockBehaviour.Properties.ofFullCopy(Blocks.PLAYER_HEAD).strength(1.0F).setId(regKey)));
	public static final RegistrySupplier<WallSkullBlock> GOAT_HEAD_WALL = BLOCKS.register("goat_head_wall", regKey -> new AnimalWallHeadBlock(AnimalHeadBlock.Types.GOAT,
					BlockBehaviour.Properties.ofFullCopy(Blocks.PLAYER_WALL_HEAD).strength(1.0F).setId(regKey)));

	public static final RegistrySupplier<AnimalHeadBlock> GOAT_SKULL_HEAD = BLOCKS.register("goat_skull_head", regKey -> new AnimalHeadBlock(AnimalHeadBlock.Types.GOAT_SKULL,
					BlockBehaviour.Properties.ofFullCopy(Blocks.SKELETON_SKULL).strength(1.0F).setId(regKey)));
	public static final RegistrySupplier<WallSkullBlock> GOAT_SKULL_HEAD_WALL = BLOCKS.register("goat_skull_head_wall", regKey -> new AnimalWallHeadBlock(AnimalHeadBlock.Types.GOAT_SKULL, BlockBehaviour.Properties
					.ofFullCopy(Blocks.SKELETON_WALL_SKULL).strength(1.0F).setId(regKey)));

	public static final RegistrySupplier<AnimalHeadBlock> PIG_HEAD = BLOCKS.register("pig_head", regKey -> new AnimalHeadBlock(AnimalHeadBlock.Types.PIG,
					BlockBehaviour.Properties.ofFullCopy(Blocks.PLAYER_HEAD).strength(1.0F).setId(regKey)));
	public static final RegistrySupplier<WallSkullBlock> PIG_HEAD_WALL = BLOCKS.register("pig_head_wall", regKey -> new AnimalWallHeadBlock(AnimalHeadBlock.Types.PIG,
					BlockBehaviour.Properties.ofFullCopy(Blocks.PLAYER_WALL_HEAD).strength(1.0F).setId(regKey)));

	public static final RegistrySupplier<AnimalHeadBlock> PIG_SKULL_HEAD = BLOCKS.register("pig_skull_head", regKey -> new AnimalHeadBlock(AnimalHeadBlock.Types.PIG_SKULL,
					BlockBehaviour.Properties.ofFullCopy(Blocks.SKELETON_SKULL).strength(1.0F).setId(regKey)));
	public static final RegistrySupplier<WallSkullBlock> PIG_SKULL_HEAD_WALL = BLOCKS.register("pig_skull_head_wall", regKey -> new AnimalWallHeadBlock(AnimalHeadBlock.Types.PIG_SKULL, BlockBehaviour.Properties
					.ofFullCopy(Blocks.SKELETON_WALL_SKULL).strength(1.0F).setId(regKey)));

	public static final RegistrySupplier<AnimalHeadBlock> SHEEP_HEAD = BLOCKS.register("sheep_head", regKey -> new AnimalHeadBlock(AnimalHeadBlock.Types.SHEEP,
					BlockBehaviour.Properties.ofFullCopy(Blocks.PLAYER_HEAD).strength(1.0F).setId(regKey)));
	public static final RegistrySupplier<WallSkullBlock> SHEEP_HEAD_WALL = BLOCKS.register("sheep_head_wall", regKey -> new AnimalWallHeadBlock(AnimalHeadBlock.Types.SHEEP,
					BlockBehaviour.Properties.ofFullCopy(Blocks.PLAYER_WALL_HEAD).strength(1.0F).setId(regKey)));

	public static final RegistrySupplier<AnimalHeadBlock> SHEEP_SKULL_HEAD = BLOCKS.register("sheep_skull_head", regKey -> new AnimalHeadBlock(AnimalHeadBlock.Types.SHEEP_SKULL,
					BlockBehaviour.Properties.ofFullCopy(Blocks.SKELETON_SKULL).strength(1.0F).setId(regKey)));
	public static final RegistrySupplier<WallSkullBlock> SHEEP_SKULL_HEAD_WALL = BLOCKS.register("sheep_skull_head_wall", regKey -> new AnimalWallHeadBlock(AnimalHeadBlock.Types.SHEEP_SKULL, BlockBehaviour.Properties
					.ofFullCopy(Blocks.SKELETON_WALL_SKULL).strength(1.0F).setId(regKey)));

	public static final RegistrySupplier<AnimalHeadBlock> RABBIT_BROWN_HEAD = BLOCKS.register("rabbit_brown_head", regKey -> new AnimalHeadBlock(AnimalHeadBlock.Types.RABBIT_BROWN,
					BlockBehaviour.Properties.ofFullCopy(Blocks.PLAYER_HEAD).strength(1.0F).setId(regKey)));
	public static final RegistrySupplier<WallSkullBlock> RABBIT_BROWN_HEAD_WALL = BLOCKS.register("rabbit_brown_head_wall", regKey -> new AnimalWallHeadBlock(AnimalHeadBlock.Types.RABBIT_BROWN, BlockBehaviour.Properties
					.ofFullCopy(Blocks.PLAYER_WALL_HEAD).strength(1.0F).setId(regKey)));

	public static final RegistrySupplier<AnimalHeadBlock> RABBIT_BLACK_HEAD = BLOCKS.register("rabbit_black_head", regKey -> new AnimalHeadBlock(AnimalHeadBlock.Types.RABBIT_BLACK,
					BlockBehaviour.Properties.ofFullCopy(Blocks.PLAYER_HEAD).strength(1.0F).setId(regKey)));
	public static final RegistrySupplier<WallSkullBlock> RABBIT_BLACK_HEAD_WALL = BLOCKS.register("rabbit_black_head_wall", regKey -> new AnimalWallHeadBlock(AnimalHeadBlock.Types.RABBIT_BLACK, BlockBehaviour.Properties
					.ofFullCopy(Blocks.PLAYER_WALL_HEAD).strength(1.0F).setId(regKey)));

	public static final RegistrySupplier<AnimalHeadBlock> RABBIT_GOLD_HEAD = BLOCKS.register("rabbit_gold_head", regKey -> new AnimalHeadBlock(AnimalHeadBlock.Types.RABBIT_GOLD,
					BlockBehaviour.Properties.ofFullCopy(Blocks.PLAYER_HEAD).strength(1.0F).setId(regKey)));
	public static final RegistrySupplier<WallSkullBlock> RABBIT_GOLD_HEAD_WALL = BLOCKS.register("rabbit_gold_head_wall", regKey -> new AnimalWallHeadBlock(AnimalHeadBlock.Types.RABBIT_GOLD, BlockBehaviour.Properties
					.ofFullCopy(Blocks.PLAYER_WALL_HEAD).strength(1.0F).setId(regKey)));

	public static final RegistrySupplier<AnimalHeadBlock> RABBIT_SALT_HEAD = BLOCKS.register("rabbit_salt_head", regKey -> new AnimalHeadBlock(AnimalHeadBlock.Types.RABBIT_SALT,
					BlockBehaviour.Properties.ofFullCopy(Blocks.PLAYER_HEAD).strength(1.0F).setId(regKey)));
	public static final RegistrySupplier<WallSkullBlock> RABBIT_SALT_HEAD_WALL = BLOCKS.register("rabbit_salt_head_wall", regKey -> new AnimalWallHeadBlock(AnimalHeadBlock.Types.RABBIT_SALT, BlockBehaviour.Properties
					.ofFullCopy(Blocks.PLAYER_WALL_HEAD).strength(1.0F).setId(regKey)));

	public static final RegistrySupplier<AnimalHeadBlock> RABBIT_SPLOTCHED_HEAD = BLOCKS.register("rabbit_splotched_head", regKey -> new AnimalHeadBlock(AnimalHeadBlock.Types.RABBIT_SPLOTCHED,
					BlockBehaviour.Properties.ofFullCopy(Blocks.PLAYER_HEAD).strength(1.0F).setId(regKey)));
	public static final RegistrySupplier<WallSkullBlock> RABBIT_SPLOTCHED_HEAD_WALL = BLOCKS.register("rabbit_splotched_head_wall", regKey -> new AnimalWallHeadBlock(AnimalHeadBlock.Types.RABBIT_SPLOTCHED, BlockBehaviour.Properties
					.ofFullCopy(Blocks.PLAYER_WALL_HEAD).strength(1.0F).setId(regKey)));

	public static final RegistrySupplier<AnimalHeadBlock> RABBIT_WHITE_HEAD = BLOCKS.register("rabbit_white_head", regKey -> new AnimalHeadBlock(AnimalHeadBlock.Types.RABBIT_WHITE,
					BlockBehaviour.Properties.ofFullCopy(Blocks.PLAYER_HEAD).strength(1.0F).setId(regKey)));
	public static final RegistrySupplier<WallSkullBlock> RABBIT_WHITE_HEAD_WALL = BLOCKS.register("rabbit_white_head_wall", regKey -> new AnimalWallHeadBlock(AnimalHeadBlock.Types.RABBIT_WHITE, BlockBehaviour.Properties
					.ofFullCopy(Blocks.PLAYER_WALL_HEAD).strength(1.0F).setId(regKey)));

	public static final RegistrySupplier<AnimalHeadBlock> RABBIT_SKULL_HEAD = BLOCKS.register("rabbit_skull_head", regKey -> new AnimalHeadBlock(AnimalHeadBlock.Types.RABBIT_SKULL,
					BlockBehaviour.Properties.ofFullCopy(Blocks.SKELETON_SKULL).strength(1.0F).setId(regKey)));
	public static final RegistrySupplier<WallSkullBlock> RABBIT_SKULL_HEAD_WALL = BLOCKS.register("rabbit_skull_head_wall", regKey -> new AnimalWallHeadBlock(AnimalHeadBlock.Types.RABBIT_SKULL, BlockBehaviour.Properties
					.ofFullCopy(Blocks.SKELETON_WALL_SKULL).strength(1.0F).setId(regKey)));

	private static final BlockSetType BARN_WOOD_SET = BlockSetType.OAK;
	private static final WoodType BARN_WOOD_TYPE = WoodType.OAK;

	public static final RegistrySupplier<Block> BARN_WOOD_BLOCK = BLOCKS.register("barn_wood_block", regKey -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(MapColor.COLOR_RED)
					.sound(SoundType.WOOD).strength(3.0F).setId(regKey)));
	public static final RegistrySupplier<StairBlock> BARN_WOOD_STAIRS = BLOCKS.register("barn_wood_stairs", regKey -> new StairBlock(BARN_WOOD_BLOCK.get().defaultBlockState(), BlockBehaviour.Properties
					.ofFullCopy(Blocks.OAK_STAIRS).mapColor(MapColor.COLOR_RED).sound(SoundType.WOOD).strength(3.0F).setId(regKey)) {
				});
	public static final RegistrySupplier<SlabBlock> BARN_WOOD_SLAB = BLOCKS.register("barn_wood_slab", regKey -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB).mapColor(MapColor.COLOR_RED)
					.sound(SoundType.WOOD).strength(3.0F).setId(regKey)));
	public static final RegistrySupplier<FenceBlock> BARN_WOOD_FENCE = BLOCKS.register("barn_wood_fence", regKey -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).mapColor(MapColor.COLOR_RED)
					.sound(SoundType.WOOD).strength(3.0F).setId(regKey)));
	public static final RegistrySupplier<FenceGateBlock> BARN_WOOD_FENCE_GATE = BLOCKS.register("barn_wood_fence_gate", regKey -> new FenceGateBlock(BARN_WOOD_TYPE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE)
					.mapColor(MapColor.COLOR_RED).sound(SoundType.WOOD).strength(3.0F).setId(regKey)));
	public static final RegistrySupplier<DoorBlock> BARN_WOOD_DOOR = BLOCKS.register("barn_wood_door", regKey -> new DoorBlock(BARN_WOOD_SET, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR)
					.mapColor(MapColor.COLOR_RED).sound(SoundType.WOOD).strength(3.0F).noOcclusion().setId(regKey)) {
				});
	public static final RegistrySupplier<TrapDoorBlock> BARN_WOOD_TRAPDOOR = BLOCKS.register("barn_wood_trapdoor", regKey -> new TrapDoorBlock(BARN_WOOD_SET, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR)
					.mapColor(MapColor.COLOR_RED).sound(SoundType.WOOD).strength(3.0F).noOcclusion().setId(regKey)) {
				});

	public static final RegistrySupplier<Block> TRIMMED_BARN_WOOD_BLOCK = BLOCKS.register("trimmed_barn_wood_block", regKey -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD).mapColor(MapColor.COLOR_RED)
					.sound(SoundType.WOOD).strength(3.0F).setId(regKey)));

}
