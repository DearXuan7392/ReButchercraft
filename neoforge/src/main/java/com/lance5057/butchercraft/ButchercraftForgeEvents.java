package com.lance5057.butchercraft;

import java.util.Optional;

import com.lance5057.butchercraft.capabilities.AnimalCareProvider;
import com.lance5057.butchercraft.entity.ai.AngryAnimalAttackGoal;
import com.lance5057.butchercraft.entity.ai.AngryAnimalTargetGoal;
import com.lance5057.butchercraft.entity.ai.LivingTemptGoal;
import com.lance5057.butchercraft.items.WolfFoodSpecialItem;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.entity.animal.cow.Cow;
import net.minecraft.world.entity.animal.goat.Goat;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.monster.skeleton.Skeleton;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.BabyEntitySpawnEvent;
import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

// 26.1: EventBusSubscriber 不再区分 bus; 动物类移入子包; 牛奶判定改用 Items.MILK_BUCKET
@EventBusSubscriber(modid = Butchercraft.MOD_ID)
public class ButchercraftForgeEvents {
	@SubscribeEvent
	public static void giveHoodsToUndead(FinalizeSpawnEvent event) {
		if (event.getLevel() instanceof ServerLevel level) {
			if (level.getRandom().nextFloat() <= ButchercraftConfig.HOOD_SPAWN_CHANCE.get().floatValue()) {
				Mob e = event.getEntity();
				if (e instanceof Zombie || e instanceof Skeleton) {
					int choice = event.getLevel().getRandom().nextInt(6);

					switch (choice) {
					case 0:
						e.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ButchercraftItems.COW_HOOD.get()));
						spawnArmy(level, e, EntityTypes.COW);
						break;
					case 1:
						e.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ButchercraftItems.GOAT_HOOD.get()));
						spawnArmy(level, e, EntityTypes.GOAT);
						break;
					case 2:
						e.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ButchercraftItems.PIG_HOOD.get()));
						spawnArmy(level, e, EntityTypes.PIG);
						break;
					case 3:
						e.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ButchercraftItems.SHEEP_HOOD.get()));
						spawnArmy(level, e, EntityTypes.SHEEP);
						break;
					case 4:
						e.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ButchercraftItems.CHICKEN_MASK.get()));
						spawnArmy(level, e, EntityTypes.CHICKEN);
						break;
					default: {
						int rabbit = event.getLevel().getRandom().nextInt(6);
						switch (rabbit) {
						case 0:
							e.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ButchercraftItems.BLACK_BUNNY_EARS.get()));
							e.setItemSlot(EquipmentSlot.LEGS, new ItemStack(ButchercraftItems.BLACK_BUNNY_TAIL.get()));
							spawnRabbitArmy(level, e, EntityTypes.RABBIT, Rabbit.Variant.BLACK);
							break;
						case 1:
							e.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ButchercraftItems.BROWN_BUNNY_EARS.get()));
							e.setItemSlot(EquipmentSlot.LEGS, new ItemStack(ButchercraftItems.BROWN_BUNNY_TAIL.get()));
							spawnRabbitArmy(level, e, EntityTypes.RABBIT, Rabbit.Variant.BROWN);
							break;
						case 2:
							e.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ButchercraftItems.GOLD_BUNNY_EARS.get()));
							e.setItemSlot(EquipmentSlot.LEGS, new ItemStack(ButchercraftItems.GOLD_BUNNY_TAIL.get()));
							spawnRabbitArmy(level, e, EntityTypes.RABBIT, Rabbit.Variant.GOLD);
							break;
						case 3:
							e.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ButchercraftItems.SALT_BUNNY_EARS.get()));
							e.setItemSlot(EquipmentSlot.LEGS, new ItemStack(ButchercraftItems.SALT_BUNNY_TAIL.get()));
							spawnRabbitArmy(level, e, EntityTypes.RABBIT, Rabbit.Variant.SALT);
							break;
						case 4:
							e.setItemSlot(EquipmentSlot.HEAD,
									new ItemStack(ButchercraftItems.SPLOTCHED_BUNNY_EARS.get()));
							e.setItemSlot(EquipmentSlot.LEGS,
									new ItemStack(ButchercraftItems.SPLOTCHED_BUNNY_TAIL.get()));
							spawnRabbitArmy(level, e, EntityTypes.RABBIT, Rabbit.Variant.WHITE_SPLOTCHED);
							break;
						default:
							e.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ButchercraftItems.WHITE_BUNNY_EARS.get()));
							e.setItemSlot(EquipmentSlot.LEGS, new ItemStack(ButchercraftItems.WHITE_BUNNY_TAIL.get()));
							spawnRabbitArmy(level, e, EntityTypes.RABBIT, Rabbit.Variant.WHITE);
							break;
						}

					}
					}
				}
			}
		}
	}

	private static void spawnArmy(ServerLevel level, Mob e, EntityType<?> type) {
		if (level.dimension() == Level.OVERWORLD)
			if (level.canSeeSky(e.blockPosition()))
				if (level.getRandom().nextFloat() <= ButchercraftConfig.HOOD_ARMY_CHANCE.get().floatValue()) {
					int animalsAmount = level.getRandom().nextInt(4) + 2;
					for (int i = 0; i < animalsAmount; i++) {
						Animal ent = (Animal) type.spawn(level, e.blockPosition()
								.offset(level.getRandom().nextInt(6) - 3, 0, level.getRandom().nextInt(6) - 3),
								EntitySpawnReason.EVENT);
						if (ent != null)
							ent.addEffect(new MobEffectInstance(ButchercraftMobEffects.BLOODLUST.asHolder(), 3600));
					}
				}
	}

	private static void spawnRabbitArmy(ServerLevel level, Mob e, EntityType<?> type, Rabbit.Variant skin) {
		if (level.dimension() == Level.OVERWORLD)
			if (level.canSeeSky(e.blockPosition()))
				if (level.getRandom().nextFloat() <= ButchercraftConfig.HOOD_ARMY_CHANCE.get().floatValue()) {
					int animalsAmount = level.getRandom().nextInt(4) + 2;
					for (int i = 0; i < animalsAmount; i++) {
						Rabbit ent = (Rabbit) type.spawn(level, e.blockPosition()
								.offset(level.getRandom().nextInt(6) - 3, 0, level.getRandom().nextInt(6) - 3),
								EntitySpawnReason.EVENT);
						if (ent != null) {
							// 26.1: Rabbit#setVariant 为 private, 通过数据组件设置
							ent.setComponent(net.minecraft.core.component.DataComponents.RABBIT_VARIANT, skin);
							ent.addEffect(new MobEffectInstance(ButchercraftMobEffects.BLOODLUST.asHolder(), 3600));
						}
					}
				}
	}

	@SubscribeEvent
	public static void bloodyTrail(FinalizeSpawnEvent event) {
		if (event.getEntity() instanceof Zombie z) {
			for (Player p : event.getLevel().players()) {
				if (p.hasEffect(ButchercraftMobEffects.BLOODTRAIL.asHolder())) {
					z.setTarget(p);
				}
			}
		}
	}

	@SubscribeEvent
	public static void breedEvent(BabyEntitySpawnEvent event) {
		if (event.getChild() != null) {
			Level level = event.getChild().level();

			if (level instanceof ServerLevel) {
				ServerLevel server = (ServerLevel) level;

				if (event.getChild() instanceof Cow) {
					Cow baby = (Cow) event.getChild();
					Cow pA = (Cow) event.getParentA();
					Cow pB = (Cow) event.getParentB();

					baby.setAge((int) (AgeableMob.BABY_START_AGE * ButchercraftConfig.AGE_MULTIPLIER.get()));
					pA.setAge((int) (6000 * ButchercraftConfig.BREEDING_MULTIPLIER.get()));
					pB.setAge((int) (6000 * ButchercraftConfig.BREEDING_MULTIPLIER.get()));

					float pAN = Optional.ofNullable(pA.getCapability(AnimalCareProvider.CARE))
							.map(i -> i.getNutrition())
							.orElse(ButchercraftConfig.WILDLIFE_NUTRITION.get().floatValue());
					float pBN = Optional.ofNullable(pB.getCapability(AnimalCareProvider.CARE))
							.map(i -> i.getNutrition())
							.orElse(ButchercraftConfig.WILDLIFE_NUTRITION.get().floatValue());

					if (pAN + pBN >= 2) {
						Optional.ofNullable(baby.getCapability(AnimalCareProvider.CARE))
								.ifPresent(i -> i.setNutrition(0.9f));
						Cow baby2 = (Cow) baby.getType().spawn(server, null, event.getCausedByPlayer(),
								pA.blockPosition(), EntitySpawnReason.BREEDING, true, false);
						if (baby2 != null) {
							baby2.setBaby(true);
							Optional.ofNullable(baby2.getCapability(AnimalCareProvider.CARE))
									.ifPresent(i -> i.setNutrition(0.9f));
						}
					} else {
						float bred = Math.max(pAN, pBN) + Math.min(pAN, pBN) / 2;
						Optional.ofNullable(baby.getCapability(AnimalCareProvider.CARE))
								.ifPresent(i -> i.setNutrition(bred));
					}
				}
			}
		}
	}

	@SubscribeEvent
	public static void cancelInteractions(PlayerInteractEvent.EntityInteract event) {
		if (event.getTarget() instanceof Villager v) {
			if (event.getEntity().hasEffect(ButchercraftMobEffects.STINKY.asHolder())
					|| event.getEntity().hasEffect(ButchercraftMobEffects.BLOODY.asHolder())) {
				v.setUnhappyCounter(40);
				if (!v.level().isClientSide()) {
					v.playSound(SoundEvents.VILLAGER_NO, 1, v.getVoicePitch());
				}
				event.setCancellationResult(InteractionResult.FAIL);
				event.setCanceled(true);
			}
		}
	}

	private static boolean isConsumable(ItemStack stack) {
		if (stack.is(net.minecraft.world.item.Items.MILK_BUCKET))
			return true;
		FoodProperties food = stack.get(net.minecraft.core.component.DataComponents.FOOD);
		return food != null || stack.getItem() instanceof PotionItem;
	}

	@SubscribeEvent
	public static void cancelEat(LivingEntityUseItemEvent.Start event) {
		if (event.getEntity().hasEffect(ButchercraftMobEffects.STINKY.asHolder())) {
			ItemStack stack = event.getItem();
			if (isConsumable(stack)) {
				event.getEntity().addEffect(new MobEffectInstance(MobEffects.NAUSEA, 100));
				event.setCanceled(true);
			}
		}
	}

	@SubscribeEvent
	public static void dirtyHands(LivingEntityUseItemEvent.Finish event) {
		if (event.getEntity().hasEffect(ButchercraftMobEffects.DIRTY.asHolder())) {
			ItemStack stack = event.getItem();
			if (isConsumable(stack)) {
				switch (event.getEntity().level().getRandom().nextInt(3)) {
				case 0:
					event.getEntity().addEffect(new MobEffectInstance(MobEffects.POISON, 600));
					break;
				case 1:
					event.getEntity().addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 600));
					break;
				default:
					event.getEntity().addEffect(new MobEffectInstance(MobEffects.HUNGER, 600));
				}
			}
		}
	}

	@SubscribeEvent
	public static void buffZombie(LivingDamageEvent.Pre event) {
		if (event.getSource().getDirectEntity() instanceof Zombie z) {
			if (event.getEntity().hasEffect(ButchercraftMobEffects.BLOODY.asHolder())) {
				z.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 300, 0));
				z.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 300, 0));
			}
		}
	}

	// Hood Tempt Goals
	@SubscribeEvent
	public static void EntityJoined(EntityJoinLevelEvent event) {
		if (event.getLevel().isClientSide())
			return;
		Entity e = event.getEntity();
		if (e instanceof Pig p) {
			p.goalSelector.addGoal(4,
					new LivingTemptGoal(p, 1.5D, Ingredient.of(ButchercraftItems.PIG_HOOD.get()), false));
			p.targetSelector.addGoal(2, new AngryAnimalTargetGoal(p));
			p.goalSelector.addGoal(2, new AngryAnimalAttackGoal(p, 1, false));
		}
		if (e instanceof Cow p) {
			p.goalSelector.addGoal(4,
					new LivingTemptGoal(p, 1.5D, Ingredient.of(ButchercraftItems.COW_HOOD.get()), false));
			p.targetSelector.addGoal(2, new AngryAnimalTargetGoal(p));
			p.goalSelector.addGoal(2, new AngryAnimalAttackGoal(p, 1, false));
		}
		if (e instanceof Sheep p) {
			p.goalSelector.addGoal(4,
					new LivingTemptGoal(p, 1.5D, Ingredient.of(ButchercraftItems.SHEEP_HOOD.get()), false));
			p.targetSelector.addGoal(2, new AngryAnimalTargetGoal(p));
			p.goalSelector.addGoal(2, new AngryAnimalAttackGoal(p, 1, false));
		}
		if (e instanceof Goat p) {
			p.goalSelector.addGoal(4,
					new LivingTemptGoal(p, 1.5D, Ingredient.of(ButchercraftItems.GOAT_HOOD.get()), false));
			p.targetSelector.addGoal(2, new AngryAnimalTargetGoal(p));
			p.goalSelector.addGoal(2, new AngryAnimalAttackGoal(p, 1, false));
		}
		if (e instanceof Chicken p) {
			p.goalSelector.addGoal(4,
					new LivingTemptGoal(p, 1.5D, Ingredient.of(ButchercraftItems.CHICKEN_MASK.get()), false));
			p.targetSelector.addGoal(2, new AngryAnimalTargetGoal(p));
			p.goalSelector.addGoal(2, new AngryAnimalAttackGoal(p, 1, false));
		}
		if (e instanceof Rabbit p) {
			p.goalSelector.addGoal(4, new LivingTemptGoal(p, 1.5D,
					Ingredient.of(ButchercraftItems.BLACK_BUNNY_EARS.get(), ButchercraftItems.BROWN_BUNNY_EARS.get(),
							ButchercraftItems.GOLD_BUNNY_EARS.get(), ButchercraftItems.SALT_BUNNY_EARS.get(),
							ButchercraftItems.SPLOTCHED_BUNNY_EARS.get(), ButchercraftItems.WHITE_BUNNY_EARS.get(),
							ButchercraftItems.BLACK_BUNNY_TAIL.get(), ButchercraftItems.BROWN_BUNNY_TAIL.get(),
							ButchercraftItems.GOLD_BUNNY_TAIL.get(), ButchercraftItems.SALT_BUNNY_TAIL.get(),
							ButchercraftItems.SPLOTCHED_BUNNY_TAIL.get(), ButchercraftItems.WHITE_BUNNY_TAIL.get()),
					false));
			p.targetSelector.addGoal(2, new AngryAnimalTargetGoal(p));
		}
	}

	@SubscribeEvent
	public static void wolfInteract(PlayerInteractEvent.EntityInteract event) {
		if (event.getItemStack().getItem() instanceof WolfFoodSpecialItem item)
			if (event.getTarget() instanceof Wolf w) {
				w.addEffect(new MobEffectInstance(item.getEffect(), 1200, 1));
				event.getItemStack().shrink(1);
				// 26.1: Wolf 的湿身抖动视觉状态 API 已变化, 此处仅保留效果
			}
	}
}
