package com.lance5057.butchercraft.workstations.hook;

import java.util.Optional;

import org.jspecify.annotations.NonNull;

import com.lance5057.butchercraft.ButchercraftBlockEntities;
import com.lance5057.butchercraft.ButchercraftRecipes;
import com.lance5057.butchercraft.workstations.bases.recipes.AnimatedRecipeItemUse;
import com.lance5057.butchercraft.workstations.bases.recipes.RecipeMobEffect;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeManager.CachedCheck;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import com.lance5057.butchercraft.platform.items.ModItemStackHandler;
import net.minecraft.world.InteractionResult;

// TODO Track recipe stage and damage tool on use
public class MeatHookBlockEntity extends BlockEntity {
	private final ModItemStackHandler inventory = createHandler();

	public boolean recipeLocked = false;
	// public NonNullList<RecipeItemUse> toolList;
	public int progress;
	public int maxProgress;
//	private Ingredient curTool;
//	public int toolCount;
	public int stage = 0;
	public boolean displayTools = true;

	private final CachedCheck<HookRecipeContainer, HookRecipe> quickCheck = RecipeManager
			.createCheck(ButchercraftRecipes.HOOK.get());

	public MeatHookBlockEntity(BlockPos pPos, BlockState pState) {
		super(ButchercraftBlockEntities.MEAT_HOOK.get(), pPos, pState);
	}

	public ModItemStackHandler getHandler() {
		return inventory;
	}

	public void setRecipe(Optional<HookRecipe> r) {

		if (r.isPresent()) {
			this.setupStage(r.get(), 0);
		} else
			this.zeroProgress();
	}

	public void zeroProgress() {
		this.progress = 0;
		this.maxProgress = 0;
//		this.curTool = null;
//		this.toolCount = 0;
		this.stage = 0;
	}

	public Optional<AnimatedRecipeItemUse> getCurrentTool() {
		return matchRecipe().map(hookRecipe -> hookRecipe.value().tools().get(stage));
	}

	protected void setupStage(HookRecipe r, int i) {

		this.progress = 0;
		this.maxProgress = r.tools().get(i).uses();
//		this.curTool = r.tools().get(i).tool();
//		this.toolCount = r.tools().get(i).count();

		this.stage = i;
	}

	boolean isFinalStage(HookRecipe r) {
		int i = r.tools().size();
		if (i - 1 > stage) {
			return false;
		}
		return true;
	}

	// Attempt to find a recipe that matches the tool and the item in its inventory
	private Optional<RecipeHolder<HookRecipe>> matchRecipe() {
		if (this.level instanceof ServerLevel serverLevel) {
			return quickCheck.getRecipeFor(new HookRecipeContainer(getInsertedItem()), serverLevel);
		}
		return Optional.empty();

	}

	private ModItemStackHandler createHandler() {
		return new ModItemStackHandler(1) {
			@Override
			protected int getStackLimit(int slot, @NonNull ItemStack stack) {
				return 1;
			}

			@Override
			protected void onContentsChanged(int slot) {
				updateInventory();
				zeroProgress();
			}

			@Override
			public boolean isItemValid(int slot, @NonNull ItemStack stack) {
				// 26.1: 客户端不再持有完整配方列表, 具体校验由 insertItem 时的配方匹配兜底
				return true;
			}
		};
	}

	public ItemStack getInsertedItem() {
		return inventory.getStackInSlot(0);
	}

	public boolean isEmpty() {
		return inventory.getStackInSlot(0).isEmpty();
	}

	// External extract handler
	public void extractItem(Player playerEntity) {
		if (!inventory.getStackInSlot(0).isEmpty()) {
			ItemStack itemStack = inventory.extractItem(0, inventory.getStackInSlot(0).getCount(), false);
			playerEntity.addItem(itemStack);
			if (this.level.getBlockState(this.worldPosition).getBlock() instanceof MeatHookBlock m) {
				m.removeBelow(level, worldPosition);
			}
		}
		updateInventory();
	}

	// External insert handler
	public void insertItem(ItemStack heldItem) {
		if (inventory.isItemValid(0, heldItem))
			if (!ItemStack.matches(inventory.insertItem(0, heldItem, true), heldItem)) {
				final int leftover = inventory.insertItem(0, heldItem.copy(), false).getCount();
				heldItem.setCount(leftover);
				if (this.level.getBlockState(this.worldPosition).getBlock() instanceof MeatHookBlock m) {
					m.placeBelow(level, getBlockState(), this.worldPosition);
				}
				this.setupStage(this.matchRecipe().get().value(), 0);
			}
		updateInventory();
	}

	public void updateInventory() {
				this.setChanged();
	}

	public InteractionResult butcher(Player p, ItemStack butcheringTool) {
		Optional<RecipeHolder<HookRecipe>> recipeOptional = matchRecipe();
		if (recipeOptional.isPresent()) {
			HookRecipe recipe = recipeOptional.get().value();
			if (recipe.tools().get(stage) == null) {
				setupStage(recipe, stage);
			}
			if (recipe.tools().get(stage).tool().test(butcheringTool)) {
				if (butcheringTool.getCount() >= recipe.tools().get(stage).count()) {
					progress++;
					if (this.progress >= this.maxProgress) {
						if (!p.isCreative()) {
							if (butcheringTool.isDamageableItem())
								butcheringTool.hurtAndBreak(1, p, EquipmentSlot.MAINHAND);
							else
								butcheringTool.shrink(1);
						}
						if (isFinalStage(recipe)) {

							dropLoot(recipe.tools().get(stage), p);
							this.inflictEffects(p, recipe.tools().get(stage));
							this.finishRecipe();
						} else {
							dropLoot(recipe.tools().get(stage), p);
							this.inflictEffects(p, recipe.tools().get(stage));
							setupStage(recipe, stage + 1);
						}

						level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_ALL);
						level.playSound(p, worldPosition, SoundEvents.SLIME_SQUISH, SoundSource.BLOCKS, 1, 1);
					} else {
						if (butcheringTool.isDamageableItem())
							butcheringTool.hurtAndBreak(1, p, EquipmentSlot.MAINHAND);
						else
							butcheringTool.setCount(butcheringTool.getCount() - recipe.tools().get(stage).uses());

						for (int i = 0; i < 1 + level.getRandom().nextInt(4); i++)
							level.addParticle(ParticleTypes.FALLING_LAVA,
									worldPosition.getX() + 0.25f + level.getRandom().nextDouble() / 2,
									worldPosition.getY() - 1.5f,
									worldPosition.getZ() + 0.25f + level.getRandom().nextDouble() / 2, 0, 0, 0);

						level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_ALL);
						level.playSound(p, worldPosition, SoundEvents.SLIME_SQUISH_SMALL, SoundSource.BLOCKS, 1, 1);

					}
				}

//				ItemStack boots = p.getInventory().getArmor(0);
//				if (boots.getItem() instanceof BootsItem)
//					boots.hurtAndBreak(1, p, EquipmentSlot.FEET);
//				else
//					p.addEffect(new MobEffectInstance(ButchercraftMobEffects.BLOODTRAIL.asHolder(), 3600, 0, false, false, true));
//
//				ItemStack apron = p.getInventory().getArmor(1);
//				if (apron.getItem() instanceof ApronItem)
//					apron.hurtAndBreak(1, p, EquipmentSlot.LEGS);
//				else
//					p.addEffect(new MobEffectInstance(ButchercraftMobEffects.BLOODY.asHolder(), 3600, 0, false, false, true));
//
//				ItemStack gloves = p.getInventory().getArmor(2);
//				if (gloves.getItem() instanceof GlovesItem)
//					gloves.hurtAndBreak(1, p, EquipmentSlot.CHEST);
//				else
//					p.addEffect(new MobEffectInstance(ButchercraftMobEffects.DIRTY.asHolder(), 3600, 0, false, false, true));
//
//				ItemStack mask = p.getInventory().getArmor(3);
//				if (mask.getItem() instanceof MaskItem)
//					mask.hurtAndBreak(1, p, EquipmentSlot.HEAD);
//				else
//					p.addEffect(new MobEffectInstance(ButchercraftMobEffects.STINKY.asHolder(), 3600, 0, false, false, true));

				this.updateInventory();
				return InteractionResult.SUCCESS;
			}

		}

		return InteractionResult.PASS;
	}

	private void dropLoot(AnimatedRecipeItemUse recipeToolsIn, Player player) {
		if (level != null && !level.isClientSide()) {
			final LootParams pParams = new LootParams.Builder((ServerLevel) level)
					.withParameter(LootContextParams.TOOL, player.getMainHandItem())
					.withParameter(LootContextParams.THIS_ENTITY, player)
									.withLuck(player.getLuck() + EnchantmentHelper.getEnchantmentLevel(player.level().registryAccess().lookupOrThrow(net.minecraft.core.registries.Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE), player))
									.create(LootContextParamSets.EMPTY);
			player.level().getServer().reloadableRegistries()
					.getLootTable(ResourceKey.create(Registries.LOOT_TABLE, recipeToolsIn.lootTable()))
					.getRandomItems(pParams).forEach(itemStack -> {
//						if (player.isCrouching())
						level.addFreshEntity(new ItemEntity(level, getBlockPos().getX() + 0.5f,
								getBlockPos().getY() - 1.5f, getBlockPos().getZ() + 0.5f, itemStack, 0, 0, 0));
//						else {
//							if (!player.getInventory().add(itemStack)) {
//								player.drop(itemStack, false);
//							}
//						}
					});

		}
	}

	private void inflictEffects(Player player, AnimatedRecipeItemUse recipeToolsIn) {
		for (RecipeMobEffect r : recipeToolsIn.effects()) {
			Optional<Holder.Reference<MobEffect>> e = BuiltInRegistries.MOB_EFFECT.get(r.rc());
			if (e.isPresent()) {
				if (player.level().getRandom().nextFloat() >= r.chance())
					player.addEffect(new MobEffectInstance(e.get(), r.duration(), r.amplify()));
			}
		}
	}

	public void finishRecipe() {
		inventory.setStackInSlot(0, ItemStack.EMPTY);
		if (this.level != null && this.level.getBlockState(worldPosition).getBlock() instanceof MeatHookBlock b) {
			b.removeBelow(level, worldPosition);
		}
	}

	@Override
	public ClientboundBlockEntityDataPacket getUpdatePacket() {
		return ClientboundBlockEntityDataPacket.create(this);
	}

	// 26.1: 方块实体存取改用 ValueInput/ValueOutput
	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		readNBT(input);
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		writeNBT(output);
	}

	private void readNBT(ValueInput input) {
		input.read("inventory", CompoundTag.CODEC)
				.ifPresent(tag -> inventory.deserializeNBT(input.lookup(), tag));
		progress = input.getIntOr("progress", 0);
		maxProgress = input.getIntOr("max_progress", 0);
		displayTools = input.getBooleanOr("display_tools", false);
		stage = input.getIntOr("stage", 0);
	}

	private void writeNBT(ValueOutput output) {
		output.store("inventory", CompoundTag.CODEC, inventory.serializeNBT(
				this.level != null ? this.level.registryAccess() : net.minecraft.core.RegistryAccess.EMPTY));
		output.putInt("progress", progress);
		output.putInt("max_progress", maxProgress);
		output.putBoolean("display_tools", displayTools);
		output.putInt("stage", stage);
	}
}
