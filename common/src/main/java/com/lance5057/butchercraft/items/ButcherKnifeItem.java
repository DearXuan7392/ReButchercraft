package com.lance5057.butchercraft.items;

import java.util.function.Consumer;

import com.lance5057.butchercraft.Butchercraft;
import com.lance5057.butchercraft.ButchercraftItems;
import com.lance5057.butchercraft.ButchercraftMobEffects;
import com.lance5057.butchercraft.tags.ButchercraftEntityTags;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Shearable;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TypedEntityData;
import net.minecraft.world.level.storage.TagValueOutput;

public class ButcherKnifeItem extends KnifeItem {

	public ButcherKnifeItem(Properties builderIn) {
		super(builderIn);
	}

	@Override
	public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity entity,
			InteractionHand hand) {

		if (entity.hasEffect(ButchercraftMobEffects.BLOODLUST.asHolder()))
			return InteractionResult.FAIL;
		if (entity instanceof Shearable target) {
			if (entity.level().isClientSide())
				return InteractionResult.SUCCESS;
			if (target.readyForShearing() && entity.level() instanceof ServerLevel serverLevel) {
				// 26.1: Shearable#shear 在服务端自行处理掉落
				target.shear(serverLevel, SoundSource.PLAYERS, stack);
			}
		}

		if (player.level() instanceof ServerLevel serverLevel) {

			if (entity.getType().builtInRegistryHolder().is(ButchercraftEntityTags.CARCASSES)
					&& entity instanceof Mob mob) {
				killAndDrop(serverLevel, player, mob);
				return InteractionResult.SUCCESS;
			}
		}

		return InteractionResult.PASS;
	}

	private void killAndDrop(ServerLevel serverLevel, Player player, Mob mob) {
		serverLevel.playSound(null, mob.blockPosition(), SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.PLAYERS, 1.0F,
				1.0F);
		// 26.1: lootTable 为 private, 通过反射清除 (NeoForge 端由 AT 处理)
		try {
			var field = net.minecraft.world.entity.Mob.class.getDeclaredField("lootTable");
			field.setAccessible(true);
			field.set(mob, java.util.Optional.empty());
		} catch (ReflectiveOperationException | IllegalArgumentException ignored) {
		}

		TagValueOutput output = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, mob.registryAccess());
		mob.save(output);
		CompoundTag tag = output.buildResult();

		ItemStack carcass = new ItemStack(ButchercraftItems.CARCASS.get());

		carcass.set(DataComponents.ENTITY_DATA, TypedEntityData.of(mob.getType(), tag));

		mob.spawnAtLocation(serverLevel, carcass);
		mob.hurtServer(serverLevel, player.damageSources().playerAttack(player), mob.getMaxHealth());
	}

	@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
			Consumer<Component> tooltipComponents, TooltipFlag tooltipFlag) {
		tooltipComponents.accept(
				Component.literal("").append(Component.translatable(Butchercraft.MOD_ID + ".butcherknife.rightclick"))
						.withStyle(ChatFormatting.DARK_PURPLE));
	}
}
