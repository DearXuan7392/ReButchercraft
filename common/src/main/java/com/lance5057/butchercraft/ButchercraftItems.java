package com.lance5057.butchercraft;

import com.lance5057.butchercraft.armor.ApronItem;
import com.lance5057.butchercraft.armor.BCArmorMaterial;
import com.lance5057.butchercraft.armor.BootsItem;
import com.lance5057.butchercraft.armor.BunnyEarsItem;
import com.lance5057.butchercraft.armor.BunnyTailItem;
import com.lance5057.butchercraft.armor.ChickenMaskItem;
import com.lance5057.butchercraft.armor.CowHoodItem;
import com.lance5057.butchercraft.armor.GlovesItem;
import com.lance5057.butchercraft.armor.GoatHoodItem;
import com.lance5057.butchercraft.armor.MaskItem;
import com.lance5057.butchercraft.armor.PaperHatItem;
import com.lance5057.butchercraft.armor.PigHoodItem;
import com.lance5057.butchercraft.armor.SheepHoodItem;
import com.lance5057.butchercraft.food.FoodsChicken;
import com.lance5057.butchercraft.food.FoodsCow;
import com.lance5057.butchercraft.food.FoodsGeneric;
import com.lance5057.butchercraft.food.FoodsPig;
import com.lance5057.butchercraft.food.FoodsRabbit;
import com.lance5057.butchercraft.food.FoodsSheep;
import com.lance5057.butchercraft.items.ButcherKnifeItem;
import com.lance5057.butchercraft.items.CarcassItem;
import com.lance5057.butchercraft.items.KnifeItem;
import com.lance5057.butchercraft.items.SoapItem;
import com.lance5057.butchercraft.items.ToolTipItem;
import com.lance5057.butchercraft.items.WolfFoodSpecialItem;

import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.item.component.CustomData;
import com.lance5057.butchercraft.platform.Registrar;
import com.lance5057.butchercraft.platform.RegistrySupplier;
import com.lance5057.butchercraft.platform.Registrar;

public class ButchercraftItems {

	public static void setup() {

	}

	public static final Registrar<CreativeModeTab> CREATIVE_MODE_TABS = new Registrar<>(Registries.CREATIVE_MODE_TAB);
	public static final Registrar<Item> ITEMS = new Registrar<>(Registries.ITEM);

	public static final RegistrySupplier<CreativeModeTab> BUTCHER_TAB = CREATIVE_MODE_TABS.register("items", regKey -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0).title(Component.translatable("itemGroup.butchercraft.items"))
					.icon(() -> new ItemStack(ButchercraftItems.BUTCHER_KNIFE.get())).build());

	public static final RegistrySupplier<Item> BUTCHER_KNIFE = ITEMS.register("butcher_knife", regKey -> new ButcherKnifeItem(new Item.Properties().setId(regKey)/* .tab(ButchercraftItems.BUTCHER_TAB) */.durability(250)));
	public static final RegistrySupplier<Item> SKINNING_KNIFE = ITEMS.register("skinning_knife", regKey -> new KnifeItem(new Item.Properties().setId(regKey)/* .tab(ButchercraftItems.BUTCHER_TAB) */.durability(250)));
	public static final RegistrySupplier<Item> BONE_SAW = ITEMS.register("bone_saw", regKey -> new KnifeItem(new Item.Properties().setId(regKey)/* .tab(ButchercraftItems.BUTCHER_TAB) */.durability(250)));
	public static final RegistrySupplier<Item> GUT_KNIFE = ITEMS.register("gut_knife", regKey -> new KnifeItem(new Item.Properties().setId(regKey)/* .tab(ButchercraftItems.BUTCHER_TAB) */.durability(250)));

	public static final RegistrySupplier<BlockItem> HOOK_BLOCK_ITEM = ITEMS.register("meat_hook_item", regKey -> new BlockItem(ButchercraftBlocks.MEAT_HOOK.get(), new Item.Properties().setId(regKey)));

	public static final RegistrySupplier<BlockItem> BUTCHER_BLOCK_BLOCK_ITEM = ITEMS.register("butcher_block_block_item", regKey -> new BlockItem(ButchercraftBlocks.BUTCHER_BLOCK.get(), new Item.Properties().setId(regKey)));

	public static final RegistrySupplier<BlockItem> GRINDER_BLOCK_ITEM = ITEMS.register("grinder_block_item", regKey -> new BlockItem(ButchercraftBlocks.GRINDER.get(), new Item.Properties().setId(regKey)));

	// Armor
	public static final RegistrySupplier<Item> MASK = ITEMS.register("mask", regKey -> new MaskItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.WOOL, ArmorType.HELMET)));
	public static final RegistrySupplier<Item> PAPER_HAT = ITEMS.register("paper_hat", regKey -> new PaperHatItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.PAPER, ArmorType.HELMET)));
	public static final RegistrySupplier<Item> APRON = ITEMS.register("apron", regKey -> new ApronItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.WOOL, ArmorType.LEGGINGS)));
	public static final RegistrySupplier<Item> GLOVES = ITEMS.register("gloves", regKey -> new GlovesItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.WOOL, ArmorType.CHESTPLATE)));
	public static final RegistrySupplier<Item> BOOTS = ITEMS.register("boots", regKey -> new BootsItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.WOOL, ArmorType.BOOTS)));

	public static final RegistrySupplier<Item> EXTRUDER_TIP = ITEMS.register("extruder_tip", regKey -> new ToolTipItem(new Item.Properties().setId(regKey), Butchercraft.MOD_ID + ".tooltip.grinder_tip"));
	public static final RegistrySupplier<Item> GRINDER_TIP = ITEMS.register("grinder_tip", regKey -> new ToolTipItem(new Item.Properties().setId(regKey), Butchercraft.MOD_ID + ".tooltip.grinder_tip"));

	public static final RegistrySupplier<SoapItem> SOAP = ITEMS.register("soap", regKey -> new SoapItem(new Item.Properties().setId(regKey).durability(16)));

	// BEEF
	public static final RegistrySupplier<Item> COOKED_BEEF_SCRAPS = ITEMS.register("cooked_beef_scraps", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsCow.COOKED_BEEF_SCRAPS)));
	public static final RegistrySupplier<Item> BEEF_SCRAPS = ITEMS.register("beef_scraps", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsCow.BEEF_SCRAPS)));
	public static final RegistrySupplier<Item> COOKED_GROUND_BEEF = ITEMS.register("cooked_ground_beef", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsCow.COOKED_GROUND_BEEF)));
	public static final RegistrySupplier<Item> GROUND_BEEF = ITEMS.register("ground_beef", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsCow.GROUND_BEEF)));
	public static final RegistrySupplier<Item> COOKED_CUBED_BEEF = ITEMS.register("cooked_cubed_beef", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsCow.COOKED_CUBED_BEEF)));
	public static final RegistrySupplier<Item> CUBED_BEEF = ITEMS.register("cubed_beef", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsCow.CUBED_BEEF)));
	public static final RegistrySupplier<Item> COOKED_BEEF_RIBS = ITEMS.register("cooked_beef_ribs", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsCow.COOKED_BEEF_RIBS)));
	public static final RegistrySupplier<Item> BEEF_RIBS = ITEMS.register("beef_ribs", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsCow.BEEF_RIBS)));
	public static final RegistrySupplier<Item> COOKED_BEEF_ROAST = ITEMS.register("cooked_beef_roast", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsCow.COOKED_ROAST)));
	public static final RegistrySupplier<Item> BEEF_ROAST = ITEMS.register("beef_roast", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsCow.ROAST)));
	public static final RegistrySupplier<Item> COOKED_BEEF_STEW_MEAT = ITEMS.register("cooked_beef_stewmeat", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsCow.COOKED_BEEF_STEWMEAT)));
	public static final RegistrySupplier<Item> BEEF_STEW_MEAT = ITEMS.register("beef_stewmeat", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsCow.BEEF_STEWMEAT)));
	public static final RegistrySupplier<Item> OXTAIL = ITEMS.register("oxtail", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsCow.OXTAIL)));
	public static final RegistrySupplier<Item> COOKED_OXTAIL = ITEMS.register("cooked_oxtail", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsCow.COOKED_OXTAIL)));
	public static final RegistrySupplier<Item> TONGUE = ITEMS.register("tongue", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsCow.BEEF_TONGUE)));
	public static final RegistrySupplier<Item> COOKED_TONGUE = ITEMS.register("cooked_tongue", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsCow.COOKED_BEEF_TONGUE)));

	// PORK
	public static final RegistrySupplier<Item> COOKED_PORK_SCRAPS = ITEMS.register("cooked_pork_scraps", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsPig.COOKED_PORK_SCRAPS)));
	public static final RegistrySupplier<Item> PORK_SCRAPS = ITEMS.register("pork_scraps", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsPig.PORK_SCRAPS)));
	public static final RegistrySupplier<Item> COOKED_GROUND_PORK = ITEMS.register("cooked_ground_pork", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsPig.COOKED_GROUND_PORK)));
	public static final RegistrySupplier<Item> GROUND_PORK = ITEMS.register("ground_pork", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsPig.GROUND_PORK)));
	public static final RegistrySupplier<Item> COOKED_CUBED_PORK = ITEMS.register("cooked_cubed_pork", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsPig.COOKED_CUBED_PORK)));
	public static final RegistrySupplier<Item> CUBED_PORK = ITEMS.register("cubed_pork", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsPig.CUBED_PORK)));
	public static final RegistrySupplier<Item> COOKED_PORK_RIBS = ITEMS.register("cooked_pork_ribs", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsPig.COOKED_PORK_RIBS)));
	public static final RegistrySupplier<Item> PORK_RIBS = ITEMS.register("pork_ribs", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsPig.PORK_RIBS)));
	public static final RegistrySupplier<Item> COOKED_PORK_ROAST = ITEMS.register("cooked_pork_roast", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsPig.COOKED_ROAST)));
	public static final RegistrySupplier<Item> PORK_ROAST = ITEMS.register("pork_roast", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsPig.ROAST)));
	public static final RegistrySupplier<Item> COOKED_PORK_STEW_MEAT = ITEMS.register("cooked_pork_stewmeat", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsPig.COOKED_PORK_STEWMEAT)));
	public static final RegistrySupplier<Item> PORK_STEW_MEAT = ITEMS.register("pork_stewmeat", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsPig.PORK_STEWMEAT)));

	// MUTTON
	public static final RegistrySupplier<Item> COOKED_MUTTON_SCRAPS = ITEMS.register("cooked_lamb_scraps", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.COOKED_MUTTON_SCRAPS)));
	public static final RegistrySupplier<Item> MUTTON_SCRAPS = ITEMS.register("lamb_scraps", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.MUTTON_SCRAPS)));
	public static final RegistrySupplier<Item> COOKED_GROUND_MUTTON = ITEMS.register("cooked_ground_lamb", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.COOKED_GROUND_MUTTON)));
	public static final RegistrySupplier<Item> GROUND_MUTTON = ITEMS.register("ground_lamb", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.GROUND_MUTTON)));
	public static final RegistrySupplier<Item> COOKED_CUBED_MUTTON = ITEMS.register("cooked_cubed_lamb", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.COOKED_CUBED_MUTTON)));
	public static final RegistrySupplier<Item> CUBED_MUTTON = ITEMS.register("cubed_lamb", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.CUBED_MUTTON)));
	public static final RegistrySupplier<Item> COOKED_MUTTON_RIBS = ITEMS.register("cooked_lamb_ribs", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.COOKED_MUTTON_RIBS)));
	public static final RegistrySupplier<Item> MUTTON_RIBS = ITEMS.register("lamb_ribs", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.MUTTON_RIBS)));
	public static final RegistrySupplier<Item> COOKED_MUTTON_ROAST = ITEMS.register("cooked_lamb_roast", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.COOKED_ROAST)));
	public static final RegistrySupplier<Item> MUTTON_ROAST = ITEMS.register("lamb_roast", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.ROAST)));
	public static final RegistrySupplier<Item> COOKED_MUTTON_STEW_MEAT = ITEMS.register("cooked_lamb_stewmeat", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.COOKED_MUTTON_STEWMEAT)));
	public static final RegistrySupplier<Item> MUTTON_STEW_MEAT = ITEMS.register("lamb_stewmeat", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.MUTTON_STEWMEAT)));

	// GOAT
	public static final RegistrySupplier<Item> COOKED_GOAT_CHOP = ITEMS.register("cooked_goat_chop", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.COOKED_MUTTON_SCRAPS)));
	public static final RegistrySupplier<Item> GOAT_CHOP = ITEMS.register("goat_chop", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.MUTTON_SCRAPS)));
	public static final RegistrySupplier<Item> COOKED_GOAT_SCRAPS = ITEMS.register("cooked_goat_scraps", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.COOKED_MUTTON_SCRAPS)));
	public static final RegistrySupplier<Item> GOAT_SCRAPS = ITEMS.register("goat_scraps", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.MUTTON_SCRAPS)));
	public static final RegistrySupplier<Item> COOKED_GROUND_GOAT = ITEMS.register("cooked_ground_goat", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.COOKED_GROUND_MUTTON)));
	public static final RegistrySupplier<Item> GROUND_GOAT = ITEMS.register("ground_goat", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.GROUND_MUTTON)));
	public static final RegistrySupplier<Item> COOKED_CUBED_GOAT = ITEMS.register("cooked_cubed_goat", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.COOKED_CUBED_MUTTON)));
	public static final RegistrySupplier<Item> CUBED_GOAT = ITEMS.register("cubed_goat", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.CUBED_MUTTON)));
	public static final RegistrySupplier<Item> COOKED_GOAT_RIBS = ITEMS.register("cooked_goat_ribs", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.COOKED_MUTTON_RIBS)));
	public static final RegistrySupplier<Item> GOAT_RIBS = ITEMS.register("goat_ribs", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.MUTTON_RIBS)));
	public static final RegistrySupplier<Item> COOKED_GOAT_ROAST = ITEMS.register("cooked_goat_roast", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.COOKED_ROAST)));
	public static final RegistrySupplier<Item> GOAT_ROAST = ITEMS.register("goat_roast", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.ROAST)));
	public static final RegistrySupplier<Item> COOKED_GOAT_STEW_MEAT = ITEMS.register("cooked_goat_stewmeat", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.COOKED_MUTTON_STEWMEAT)));
	public static final RegistrySupplier<Item> GOAT_STEW_MEAT = ITEMS.register("goat_stewmeat", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsSheep.MUTTON_STEWMEAT)));

	// Chicken
	public static final RegistrySupplier<Item> CHICKEN_BREAST = ITEMS.register("chicken_breast", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsChicken.BREAST)));
	public static final RegistrySupplier<Item> CUBED_CHICKEN = ITEMS.register("cubed_chicken", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsChicken.CUBED)));
	public static final RegistrySupplier<Item> GROUND_CHICKEN = ITEMS.register("ground_chicken", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsChicken.GROUND)));
	public static final RegistrySupplier<Item> CHICKEN_LEG = ITEMS.register("chicken_leg", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsChicken.LEG)));
	public static final RegistrySupplier<Item> CHICKEN_SCRAPS = ITEMS.register("chicken_scraps", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsChicken.SCRAPS)));
	public static final RegistrySupplier<Item> CHICKEN_THIGH = ITEMS.register("chicken_thigh", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsChicken.THIGH)));
	public static final RegistrySupplier<Item> CHICKEN_WING = ITEMS.register("chicken_wing", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsChicken.WING)));
	public static final RegistrySupplier<Item> STEW_CHICKEN = ITEMS.register("chicken_stewmeat", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsChicken.STEW)));
	public static final RegistrySupplier<Item> COOKED_STEW_CHICKEN = ITEMS.register("cooked_chicken_stewmeat", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsChicken.COOKED_STEW)));
	public static final RegistrySupplier<Item> COOKED_CHICKEN_BREAST = ITEMS.register("cooked_chicken_breast", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsChicken.COOKED_BREAST)));
	public static final RegistrySupplier<Item> COOKED_CUBED_CHICKEN = ITEMS.register("cooked_cubed_chicken", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsChicken.COOKED_CUBED)));
	public static final RegistrySupplier<Item> COOKED_GROUND_CHICKEN = ITEMS.register("cooked_ground_chicken", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsChicken.COOKED_GROUND)));
	public static final RegistrySupplier<Item> COOKED_CHICKEN_LEG = ITEMS.register("cooked_chicken_leg", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsChicken.COOKED_LEG)));
	public static final RegistrySupplier<Item> COOKED_CHICKEN_SCRAPS = ITEMS.register("cooked_chicken_scraps", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsChicken.COOKED_SCRAPS)));
	public static final RegistrySupplier<Item> COOKED_CHICKEN_THIGH = ITEMS.register("cooked_chicken_thigh", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsChicken.COOKED_THIGH)));
	public static final RegistrySupplier<Item> COOKED_CHICKEN_WING = ITEMS.register("cooked_chicken_wing", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsChicken.COOKED_WING)));

	// Rabbit
	public static final RegistrySupplier<Item> RABBIT_SADDLE = ITEMS.register("rabbit_saddle", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsRabbit.SADDLE)));
	public static final RegistrySupplier<Item> CUBED_RABBIT = ITEMS.register("cubed_rabbit", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsRabbit.CUBED)));
	public static final RegistrySupplier<Item> GROUND_RABBIT = ITEMS.register("ground_rabbit", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsRabbit.GROUND)));
	public static final RegistrySupplier<Item> RABBIT_LEG = ITEMS.register("rabbit_leg", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsRabbit.LEG)));
	public static final RegistrySupplier<Item> RABBIT_SCRAPS = ITEMS.register("rabbit_scraps", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsRabbit.SCRAPS)));
	public static final RegistrySupplier<Item> RABBIT_THIGH = ITEMS.register("rabbit_thigh", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsRabbit.THIGH)));
	public static final RegistrySupplier<Item> STEW_RABBIT = ITEMS.register("rabbit_stewmeat", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsRabbit.STEW)));
	public static final RegistrySupplier<Item> COOKED_RABBIT_SADDLE = ITEMS.register("cooked_rabbit_saddle", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsRabbit.COOKED_SADDLE)));
	public static final RegistrySupplier<Item> COOKED_CUBED_RABBIT = ITEMS.register("cooked_cubed_rabbit", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsRabbit.COOKED_CUBED)));
	public static final RegistrySupplier<Item> COOKED_GROUND_RABBIT = ITEMS.register("cooked_ground_rabbit", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsRabbit.COOKED_GROUND)));
	public static final RegistrySupplier<Item> COOKED_RABBIT_LEG = ITEMS.register("cooked_rabbit_leg", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsRabbit.COOKED_LEG)));
	public static final RegistrySupplier<Item> COOKED_RABBIT_SCRAPS = ITEMS.register("cooked_rabbit_scraps", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsRabbit.COOKED_SCRAPS)));
	public static final RegistrySupplier<Item> COOKED_RABBIT_THIGH = ITEMS.register("cooked_rabbit_thigh", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsRabbit.COOKED_THIGH)));
	public static final RegistrySupplier<Item> COOKED_STEW_RABBIT = ITEMS.register("cooked_rabbit_stewmeat", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsRabbit.COOKED_STEW)));

	// OFFAL
	public static final RegistrySupplier<Item> COOKED_TRIPE = ITEMS.register("cooked_tripe", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.COOKED_TRIPE)));
	public static final RegistrySupplier<Item> TRIPE = ITEMS.register("tripe", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.TRIPE)));
	public static final RegistrySupplier<Item> COOKED_STOMACH = ITEMS.register("cooked_stomach", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.COOKED_STOMACH)));
	public static final RegistrySupplier<Item> STOMACH = ITEMS.register("stomach", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.STOMACH)));
	public static final RegistrySupplier<Item> COOKED_LUNG = ITEMS.register("cooked_lung", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.COOKED_LUNG)));
	public static final RegistrySupplier<Item> LUNG = ITEMS.register("lung", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.LUNG)));
	public static final RegistrySupplier<Item> COOKED_LIVER = ITEMS.register("cooked_liver", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.COOKED_LIVER)));
	public static final RegistrySupplier<Item> LIVER = ITEMS.register("liver", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.LIVER)));
	public static final RegistrySupplier<Item> COOKED_KIDNEY = ITEMS.register("cooked_kidney", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.COOKED_KIDNEY)));
	public static final RegistrySupplier<Item> KIDNEY = ITEMS.register("kidney", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.KIDNEY)));
	public static final RegistrySupplier<Item> COOKED_HEART = ITEMS.register("cooked_heart", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.COOKED_HEART)));
	public static final RegistrySupplier<Item> HEART = ITEMS.register("heart", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.HEART)));
	public static final RegistrySupplier<Item> COOKED_BRAIN = ITEMS.register("cooked_brain", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.COOKED_BRAIN)));
	public static final RegistrySupplier<Item> BRAIN = ITEMS.register("brain", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.BRAIN)));
	public static final RegistrySupplier<Item> EYEBALL = ITEMS.register("eyeball", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.EYEBALL)));
	public static final RegistrySupplier<Item> COOKED_EYEBALL = ITEMS.register("cooked_eyeball", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.COOKED_EYEBALL)));
	public static final RegistrySupplier<Item> WATTLE = ITEMS.register("wattle", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsChicken.WATTLE)));
	public static final RegistrySupplier<Item> COOKED_WATTLE = ITEMS.register("cooked_wattle", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsChicken.COOKED_WATTLE)));

	public static final RegistrySupplier<Item> CASING = ITEMS.register("casing", regKey -> new Item(new Item.Properties().setId(regKey)));

	public static final RegistrySupplier<Item> BEAK = ITEMS.register("beak", regKey -> new Item(new Item.Properties().setId(regKey)));

	public static final RegistrySupplier<CarcassItem> COW_CARCASS = ITEMS.register("cow_carcass", regKey -> new CarcassItem(new Item.Properties().setId(regKey).stacksTo(1)));
	public static final RegistrySupplier<CarcassItem> SHEEP_CARCASS = ITEMS.register("sheep_carcass", regKey -> new CarcassItem(new Item.Properties().setId(regKey).stacksTo(1)));
	public static final RegistrySupplier<CarcassItem> PIG_CARCASS = ITEMS.register("pig_carcass", regKey -> new CarcassItem(new Item.Properties().setId(regKey).stacksTo(1)));
	public static final RegistrySupplier<CarcassItem> CHICKEN_CARCASS = ITEMS.register("chicken_carcass", regKey -> new CarcassItem(new Item.Properties().setId(regKey).stacksTo(1)));
	public static final RegistrySupplier<CarcassItem> GOAT_CARCASS = ITEMS.register("goat_carcass", regKey -> new CarcassItem(new Item.Properties().setId(regKey).stacksTo(1)));

	public static final RegistrySupplier<CarcassItem> BLACK_RABBIT_CARCASS = ITEMS.register("black_rabbit_carcass", regKey -> new CarcassItem(new Item.Properties().setId(regKey).stacksTo(1)));
	public static final RegistrySupplier<CarcassItem> BROWN_RABBIT_CARCASS = ITEMS.register("brown_rabbit_carcass", regKey -> new CarcassItem(new Item.Properties().setId(regKey).stacksTo(1)));
	public static final RegistrySupplier<CarcassItem> SPLOTCHED_RABBIT_CARCASS = ITEMS.register("splotched_rabbit_carcass", regKey -> new CarcassItem(new Item.Properties().setId(regKey).stacksTo(1)));
	public static final RegistrySupplier<CarcassItem> GOLD_RABBIT_CARCASS = ITEMS.register("gold_rabbit_carcass", regKey -> new CarcassItem(new Item.Properties().setId(regKey).stacksTo(1)));
	public static final RegistrySupplier<CarcassItem> SALT_RABBIT_CARCASS = ITEMS.register("salt_rabbit_carcass", regKey -> new CarcassItem(new Item.Properties().setId(regKey).stacksTo(1)));
	public static final RegistrySupplier<CarcassItem> WHITE_RABBIT_CARCASS = ITEMS.register("white_rabbit_carcass", regKey -> new CarcassItem(new Item.Properties().setId(regKey).stacksTo(1)));

	public static final RegistrySupplier<CarcassItem> CARCASS = ITEMS.register("carcass", regKey -> new CarcassItem(
					new Item.Properties().setId(regKey).stacksTo(1)));

	public static final RegistrySupplier<BunnyTailItem> BLACK_BUNNY_TAIL = ITEMS.register("black_bunny_tail", regKey -> new BunnyTailItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.BUNNY_BLACK, ArmorType.LEGGINGS)));
	public static final RegistrySupplier<BunnyTailItem> BROWN_BUNNY_TAIL = ITEMS.register("brown_bunny_tail", regKey -> new BunnyTailItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.BUNNY_BROWN, ArmorType.LEGGINGS)));
	public static final RegistrySupplier<BunnyTailItem> SPLOTCHED_BUNNY_TAIL = ITEMS.register("splotched_bunny_tail", regKey -> new BunnyTailItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.BUNNY_SPLOTCHED, ArmorType.LEGGINGS)));
	public static final RegistrySupplier<BunnyTailItem> GOLD_BUNNY_TAIL = ITEMS.register("gold_bunny_tail", regKey -> new BunnyTailItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.BUNNY_GOLD, ArmorType.LEGGINGS)));
	public static final RegistrySupplier<BunnyTailItem> SALT_BUNNY_TAIL = ITEMS.register("salt_bunny_tail", regKey -> new BunnyTailItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.BUNNY_SALT, ArmorType.LEGGINGS)));
	public static final RegistrySupplier<BunnyTailItem> WHITE_BUNNY_TAIL = ITEMS.register("white_bunny_tail", regKey -> new BunnyTailItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.BUNNY_WHITE, ArmorType.LEGGINGS)));

	public static final RegistrySupplier<BunnyEarsItem> BLACK_BUNNY_EARS = ITEMS.register("black_bunny_ears", regKey -> new BunnyEarsItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.BUNNY_BLACK, ArmorType.HELMET)));
	public static final RegistrySupplier<BunnyEarsItem> BROWN_BUNNY_EARS = ITEMS.register("brown_bunny_ears", regKey -> new BunnyEarsItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.BUNNY_BROWN, ArmorType.HELMET)));
	public static final RegistrySupplier<BunnyEarsItem> SPLOTCHED_BUNNY_EARS = ITEMS.register("splotched_bunny_ears", regKey -> new BunnyEarsItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.BUNNY_SPLOTCHED, ArmorType.HELMET)));
	public static final RegistrySupplier<BunnyEarsItem> GOLD_BUNNY_EARS = ITEMS.register("gold_bunny_ears", regKey -> new BunnyEarsItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.BUNNY_GOLD, ArmorType.HELMET)));
	public static final RegistrySupplier<BunnyEarsItem> SALT_BUNNY_EARS = ITEMS.register("salt_bunny_ears", regKey -> new BunnyEarsItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.BUNNY_SALT, ArmorType.HELMET)));
	public static final RegistrySupplier<BunnyEarsItem> WHITE_BUNNY_EARS = ITEMS.register("white_bunny_ears", regKey -> new BunnyEarsItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.BUNNY_WHITE, ArmorType.HELMET)));

	public static final RegistrySupplier<PigHoodItem> PIG_HOOD = ITEMS.register("pig_hood", regKey -> new PigHoodItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.PIG_HOOD, ArmorType.HELMET)));
	public static final RegistrySupplier<CowHoodItem> COW_HOOD = ITEMS.register("cow_hood", regKey -> new CowHoodItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.COW_HOOD, ArmorType.HELMET)));
	public static final RegistrySupplier<SheepHoodItem> SHEEP_HOOD = ITEMS.register("sheep_hood", regKey -> new SheepHoodItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.SHEEP_HOOD, ArmorType.HELMET)));
	public static final RegistrySupplier<GoatHoodItem> GOAT_HOOD = ITEMS.register("goat_hood", regKey -> new GoatHoodItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.GOAT_HOOD, ArmorType.HELMET)));
	public static final RegistrySupplier<ChickenMaskItem> CHICKEN_MASK = ITEMS.register("chicken_mask", regKey -> new ChickenMaskItem(new Item.Properties().setId(regKey).humanoidArmor(BCArmorMaterial.CHICKEN_MASK, ArmorType.HELMET)));

	public static final RegistrySupplier<BlockItem> COW_HIDE = ITEMS.register("cow_hide", regKey -> new BlockItem(ButchercraftBlocks.COW_HIDE_CARPET.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> PIG_HIDE = ITEMS.register("pig_hide", regKey -> new BlockItem(ButchercraftBlocks.PIG_HIDE_CARPET.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> SHEEP_HIDE = ITEMS.register("sheep_hide", regKey -> new BlockItem(ButchercraftBlocks.SHEEP_HIDE_CARPET.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> GOAT_HIDE = ITEMS.register("goat_hide", regKey -> new BlockItem(ButchercraftBlocks.GOAT_HIDE_CARPET.get(), new Item.Properties().setId(regKey)));

	public static final RegistrySupplier<BlockItem> TAXIDERMY_COW_ITEM_BLOCK = ITEMS.register("taxidermy_cow_item_block", regKey -> new BlockItem(ButchercraftBlocks.TAXIDERMY_COW_BLOCK.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> TAXIDERMY_PIG_ITEM_BLOCK = ITEMS.register("taxidermy_pig_item_block", regKey -> new BlockItem(ButchercraftBlocks.TAXIDERMY_PIG_BLOCK.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> TAXIDERMY_SHEEP_ITEM_BLOCK = ITEMS.register("taxidermy_sheep_item_block", regKey -> new BlockItem(ButchercraftBlocks.TAXIDERMY_SHEEP_BLOCK.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> TAXIDERMY_GOAT_ITEM_BLOCK = ITEMS.register("taxidermy_goat_item_block", regKey -> new BlockItem(ButchercraftBlocks.TAXIDERMY_GOAT_BLOCK.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> TAXIDERMY_CHICKEN_ITEM_BLOCK = ITEMS.register("taxidermy_chicken_item_block", regKey -> new BlockItem(ButchercraftBlocks.TAXIDERMY_CHICKEN_BLOCK.get(), new Item.Properties().setId(regKey)));

	public static final RegistrySupplier<BlockItem> TAXIDERMY_BLACK_RABBIT_ITEM_BLOCK = ITEMS.register("taxidermy_black_rabbit_item_block", regKey -> new BlockItem(ButchercraftBlocks.TAXIDERMY_BLACK_RABBIT_BLOCK.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> TAXIDERMY_BROWN_RABBIT_ITEM_BLOCK = ITEMS.register("taxidermy_brown_rabbit_item_block", regKey -> new BlockItem(ButchercraftBlocks.TAXIDERMY_BROWN_RABBIT_BLOCK.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> TAXIDERMY_GOLD_RABBIT_ITEM_BLOCK = ITEMS.register("taxidermy_gold_rabbit_item_block", regKey -> new BlockItem(ButchercraftBlocks.TAXIDERMY_GOLD_RABBIT_BLOCK.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> TAXIDERMY_SALT_RABBIT_ITEM_BLOCK = ITEMS.register("taxidermy_salt_rabbit_item_block", regKey -> new BlockItem(ButchercraftBlocks.TAXIDERMY_SALT_RABBIT_BLOCK.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> TAXIDERMY_WHITE_RABBIT_ITEM_BLOCK = ITEMS.register("taxidermy_white_rabbit_item_block", regKey -> new BlockItem(ButchercraftBlocks.TAXIDERMY_WHITE_RABBIT_BLOCK.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> TAXIDERMY_SPLOTCHED_RABBIT_ITEM_BLOCK = ITEMS.register("taxidermy_splotched_rabbit_item_block", regKey -> new BlockItem(ButchercraftBlocks.TAXIDERMY_SPLOTCHED_RABBIT_BLOCK.get(), new Item.Properties().setId(regKey)));

	public static final RegistrySupplier<Item> LEATHER_SCRAP = ITEMS.register("leather_scrap", regKey -> new Item(new Item.Properties().setId(regKey)/* .tab(ButchercraftItems.BUTCHER_TAB) */));
	public static final RegistrySupplier<Item> LEATHER_CORD = ITEMS.register("leather_cord", regKey -> new Item(new Item.Properties().setId(regKey)/* .tab(ButchercraftItems.BUTCHER_TAB) */));
	public static final RegistrySupplier<Item> FAT = ITEMS.register("fat", regKey -> new Item(new Item.Properties().setId(regKey)/* .tab(ButchercraftItems.BUTCHER_TAB) */));
	public static final RegistrySupplier<Item> SINEW = ITEMS.register("sinew", regKey -> new Item(new Item.Properties().setId(regKey)/* .tab(ButchercraftItems.BUTCHER_TAB) */));
	public static final RegistrySupplier<Item> HORN = ITEMS.register("horn", regKey -> new Item(new Item.Properties().setId(regKey)/* .tab(ButchercraftItems.BUTCHER_TAB) */));
	public static final RegistrySupplier<Item> LARD = ITEMS.register("lard", regKey -> new Item(new Item.Properties().setId(regKey)/* .tab(ButchercraftItems.BUTCHER_TAB) */));
	public static final RegistrySupplier<Item> GELATIN = ITEMS.register("gelatin", regKey -> new Item(new Item.Properties().setId(regKey)/* .tab(ButchercraftItems.BUTCHER_TAB) */));

	public static final RegistrySupplier<BlockItem> BEEF_BLOCK_ITEM = ITEMS.register("beef_block_item", regKey -> new BlockItem(ButchercraftBlocks.BEEF_BLOCK.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> COOKED_BEEF_BLOCK_ITEM = ITEMS.register("cooked_beef_block_item", regKey -> new BlockItem(ButchercraftBlocks.COOKED_BEEF_BLOCK.get(), new Item.Properties().setId(regKey)));

	public static final RegistrySupplier<BlockItem> PORK_BLOCK_ITEM = ITEMS.register("pork_block_item", regKey -> new BlockItem(ButchercraftBlocks.PORK_BLOCK.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> COOKED_PORK_BLOCK_ITEM = ITEMS.register("cooked_pork_block_item", regKey -> new BlockItem(ButchercraftBlocks.COOKED_PORK_BLOCK.get(), new Item.Properties().setId(regKey)));

	public static final RegistrySupplier<BlockItem> MUTTON_BLOCK_ITEM = ITEMS.register("lamb_block_item", regKey -> new BlockItem(ButchercraftBlocks.MUTTON_BLOCK.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> COOKED_MUTTON_BLOCK_ITEM = ITEMS.register("cooked_lamb_block_item", regKey -> new BlockItem(ButchercraftBlocks.COOKED_MUTTON_BLOCK.get(), new Item.Properties().setId(regKey)));

	public static final RegistrySupplier<BlockItem> RABBIT_BLOCK_ITEM = ITEMS.register("rabbit_block_item", regKey -> new BlockItem(ButchercraftBlocks.RABBIT_BLOCK.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> COOKED_RABBIT_BLOCK_ITEM = ITEMS.register("cooked_rabbit_block_item", regKey -> new BlockItem(ButchercraftBlocks.COOKED_RABBIT_BLOCK.get(), new Item.Properties().setId(regKey)));

	public static final RegistrySupplier<BlockItem> CHICKEN_BLOCK_ITEM = ITEMS.register("chicken_block_item", regKey -> new BlockItem(ButchercraftBlocks.CHICKEN_BLOCK.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> COOKED_CHICKEN_BLOCK_ITEM = ITEMS.register("cooked_chicken_block_item", regKey -> new BlockItem(ButchercraftBlocks.COOKED_CHICKEN_BLOCK.get(), new Item.Properties().setId(regKey)));

	public static final RegistrySupplier<BlockItem> GOAT_BLOCK_ITEM = ITEMS.register("goat_block_item", regKey -> new BlockItem(ButchercraftBlocks.GOAT_BLOCK.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> COOKED_GOAT_BLOCK_ITEM = ITEMS.register("cooked_goat_block_item", regKey -> new BlockItem(ButchercraftBlocks.COOKED_GOAT_BLOCK.get(), new Item.Properties().setId(regKey)));

	public static final RegistrySupplier<BlockItem> SAUSAGE_BLOCK_ITEM = ITEMS.register("sausage_block_item", regKey -> new BlockItem(ButchercraftBlocks.SAUSAGE_BLOCK.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> COOKED_SAUSAGE_BLOCK_ITEM = ITEMS.register("cooked_sausage_block_item", regKey -> new BlockItem(ButchercraftBlocks.COOKED_SAUSAGE_BLOCK.get(), new Item.Properties().setId(regKey)));

	public static final RegistrySupplier<BlockItem> BLOOD_SAUSAGE_BLOCK_ITEM = ITEMS.register("blood_sausage_block_item", regKey -> new BlockItem(ButchercraftBlocks.BLOOD_SAUSAGE_BLOCK.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> COOKED_BLOOD_SAUSAGE_BLOCK_ITEM = ITEMS.register("cooked_blood_sausage_block_item", regKey -> new BlockItem(ButchercraftBlocks.COOKED_BLOOD_SAUSAGE_BLOCK.get(), new Item.Properties().setId(regKey)));

	public static final RegistrySupplier<Item> SAUSAGE_LINKED = ITEMS.register("sausage_linked", regKey -> new Item(new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<Item> SAUSAGE = ITEMS.register("sausage", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.SAUSAGE)));
	public static final RegistrySupplier<Item> COOKED_SAUSAGE = ITEMS.register("cooked_sausage", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.COOKED_SAUSAGE)));

	public static final RegistrySupplier<Item> BLOOD_SAUSAGE_MIX = ITEMS.register("blood_sausage_mix", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.SAUSAGE)));
	public static final RegistrySupplier<Item> BLOOD_SAUSAGE_LINKED = ITEMS.register("blood_sausage_linked", regKey -> new Item(new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<Item> BLOOD_SAUSAGE = ITEMS.register("blood_sausage", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.SAUSAGE)));
	public static final RegistrySupplier<Item> COOKED_BLOOD_SAUSAGE = ITEMS.register("cooked_blood_sausage", regKey -> new Item(new Item.Properties().setId(regKey).food(FoodsGeneric.COOKED_BLOOD_SAUSAGE)));

	// BLOOD_FLUID_BUCKET 已移至 neoforge 端 ButchercraftFluids (依赖 NeoForge 流体体系)
	public static final RegistrySupplier<Item> BLOOD_FLUID_BOTTLE = ITEMS.register("blood_fluid_bottle", regKey -> new Item(new Item.Properties().setId(regKey).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));

//	public static final RegistrySupplier<Item> TANNING_FLUID_BUCKET = ITEMS.register("tanning_fluid_bucket",
//			() -> new BucketItem(ButchercraftFluids.TANNING_FLUID,
//					new Item.Properties().setId(regKey).craftRemainder(Items.BUCKET).stacksTo(1)));

	public static final RegistrySupplier<Item> COW_HEAD_ITEM = ITEMS.register("cow_head_item", regKey -> new StandingAndWallBlockItem(ButchercraftBlocks.COW_HEAD.get(),
					ButchercraftBlocks.COW_HEAD_WALL.get(), Direction.DOWN, (new Item.Properties().setId(regKey)).rarity(Rarity.UNCOMMON)));
	public static final RegistrySupplier<Item> COW_SKULL_HEAD_ITEM = ITEMS.register("cow_skull_head_item", regKey -> new StandingAndWallBlockItem(ButchercraftBlocks.COW_SKULL_HEAD.get(),
					ButchercraftBlocks.COW_SKULL_HEAD_WALL.get(), Direction.DOWN, (new Item.Properties().setId(regKey)).rarity(Rarity.UNCOMMON)));

	public static final RegistrySupplier<Item> SHEEP_HEAD_ITEM = ITEMS.register("sheep_head_item", regKey -> new StandingAndWallBlockItem(ButchercraftBlocks.SHEEP_HEAD.get(),
					ButchercraftBlocks.SHEEP_HEAD_WALL.get(), Direction.DOWN, (new Item.Properties().setId(regKey)).rarity(Rarity.UNCOMMON)));
	public static final RegistrySupplier<Item> SHEEP_SKULL_HEAD_ITEM = ITEMS.register("sheep_skull_head_item", regKey -> new StandingAndWallBlockItem(ButchercraftBlocks.SHEEP_SKULL_HEAD.get(),
					ButchercraftBlocks.SHEEP_SKULL_HEAD_WALL.get(), Direction.DOWN, (new Item.Properties().setId(regKey)).rarity(Rarity.UNCOMMON)));

	public static final RegistrySupplier<Item> PIG_HEAD_ITEM = ITEMS.register("pig_head_item", regKey -> new StandingAndWallBlockItem(ButchercraftBlocks.PIG_HEAD.get(),
					ButchercraftBlocks.PIG_HEAD_WALL.get(), Direction.DOWN, (new Item.Properties().setId(regKey)).rarity(Rarity.UNCOMMON)));
	public static final RegistrySupplier<Item> PIG_SKULL_HEAD_ITEM = ITEMS.register("pig_skull_head_item", regKey -> new StandingAndWallBlockItem(ButchercraftBlocks.PIG_SKULL_HEAD.get(),
					ButchercraftBlocks.PIG_SKULL_HEAD_WALL.get(), Direction.DOWN, (new Item.Properties().setId(regKey)).rarity(Rarity.UNCOMMON)));

	public static final RegistrySupplier<Item> GOAT_HEAD_ITEM = ITEMS.register("goat_head_item", regKey -> new StandingAndWallBlockItem(ButchercraftBlocks.GOAT_HEAD.get(),
					ButchercraftBlocks.GOAT_HEAD_WALL.get(), Direction.DOWN, (new Item.Properties().setId(regKey)).rarity(Rarity.UNCOMMON)));
	public static final RegistrySupplier<Item> GOAT_SKULL_HEAD_ITEM = ITEMS.register("goat_skull_head_item", regKey -> new StandingAndWallBlockItem(ButchercraftBlocks.GOAT_SKULL_HEAD.get(),
					ButchercraftBlocks.GOAT_SKULL_HEAD_WALL.get(), Direction.DOWN, (new Item.Properties().setId(regKey)).rarity(Rarity.UNCOMMON)));

	public static final RegistrySupplier<Item> CHICKEN_HEAD_ITEM = ITEMS.register("chicken_head_item", regKey -> new StandingAndWallBlockItem(ButchercraftBlocks.CHICKEN_HEAD.get(),
					ButchercraftBlocks.CHICKEN_HEAD_WALL.get(), Direction.DOWN, (new Item.Properties().setId(regKey)).rarity(Rarity.UNCOMMON)));
	public static final RegistrySupplier<Item> CHICKEN_SKULL_HEAD_ITEM = ITEMS.register("chicken_skull_head_item", regKey -> new StandingAndWallBlockItem(ButchercraftBlocks.CHICKEN_SKULL_HEAD.get(),
					ButchercraftBlocks.CHICKEN_SKULL_HEAD_WALL.get(), Direction.DOWN, (new Item.Properties().setId(regKey)).rarity(Rarity.UNCOMMON)));

	public static final RegistrySupplier<Item> RABBIT_BROWN_HEAD_ITEM = ITEMS.register("rabbit_brown_head_item", regKey -> new StandingAndWallBlockItem(ButchercraftBlocks.RABBIT_BROWN_HEAD.get(),
					ButchercraftBlocks.RABBIT_BROWN_HEAD_WALL.get(), Direction.DOWN, (new Item.Properties().setId(regKey)).rarity(Rarity.UNCOMMON)));

	public static final RegistrySupplier<Item> RABBIT_BLACK_HEAD_ITEM = ITEMS.register("rabbit_black_head_item", regKey -> new StandingAndWallBlockItem(ButchercraftBlocks.RABBIT_BLACK_HEAD.get(),
					ButchercraftBlocks.RABBIT_BLACK_HEAD_WALL.get(), Direction.DOWN, (new Item.Properties().setId(regKey)).rarity(Rarity.UNCOMMON)));

	public static final RegistrySupplier<Item> RABBIT_GOLD_HEAD_ITEM = ITEMS.register("rabbit_gold_head_item", regKey -> new StandingAndWallBlockItem(ButchercraftBlocks.RABBIT_GOLD_HEAD.get(),
					ButchercraftBlocks.RABBIT_GOLD_HEAD_WALL.get(), Direction.DOWN, (new Item.Properties().setId(regKey)).rarity(Rarity.UNCOMMON)));

	public static final RegistrySupplier<Item> RABBIT_SALT_HEAD_ITEM = ITEMS.register("rabbit_salt_head_item", regKey -> new StandingAndWallBlockItem(ButchercraftBlocks.RABBIT_SALT_HEAD.get(),
					ButchercraftBlocks.RABBIT_SALT_HEAD_WALL.get(), Direction.DOWN, (new Item.Properties().setId(regKey)).rarity(Rarity.UNCOMMON)));

	public static final RegistrySupplier<Item> RABBIT_SPLOTCHED_HEAD_ITEM = ITEMS.register("rabbit_splotched_head_item", regKey -> new StandingAndWallBlockItem(ButchercraftBlocks.RABBIT_SPLOTCHED_HEAD.get(),
					ButchercraftBlocks.RABBIT_SPLOTCHED_HEAD_WALL.get(),
					Direction.DOWN, (new Item.Properties().setId(regKey)).rarity(Rarity.UNCOMMON)));

	public static final RegistrySupplier<Item> RABBIT_WHITE_HEAD_ITEM = ITEMS.register("rabbit_white_head_item", regKey -> new StandingAndWallBlockItem(ButchercraftBlocks.RABBIT_WHITE_HEAD.get(),
					ButchercraftBlocks.RABBIT_WHITE_HEAD_WALL.get(), Direction.DOWN, (new Item.Properties().setId(regKey)).rarity(Rarity.UNCOMMON)));

	public static final RegistrySupplier<Item> RABBIT_SKULL_HEAD_ITEM = ITEMS.register("rabbit_skull_head_item", regKey -> new StandingAndWallBlockItem(ButchercraftBlocks.RABBIT_SKULL_HEAD.get(),
					ButchercraftBlocks.RABBIT_SKULL_HEAD_WALL.get(), Direction.DOWN, (new Item.Properties().setId(regKey)).rarity(Rarity.UNCOMMON)));

	public static final RegistrySupplier<BlockItem> BARN_WOOD_BLOCK_ITEM = ITEMS.register("barn_wood_block_item", regKey -> new BlockItem(ButchercraftBlocks.BARN_WOOD_BLOCK.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> BARN_WOOD_DOOR_ITEM = ITEMS.register("barn_wood_door_item", regKey -> new BlockItem(ButchercraftBlocks.BARN_WOOD_DOOR.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> BARN_WOOD_SLAB_ITEM = ITEMS.register("barn_wood_slab_item", regKey -> new BlockItem(ButchercraftBlocks.BARN_WOOD_SLAB.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> BARN_WOOD_STAIRS_ITEM = ITEMS.register("barn_wood_stairs_item", regKey -> new BlockItem(ButchercraftBlocks.BARN_WOOD_STAIRS.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> BARN_WOOD_TRAPDOOR_ITEM = ITEMS.register("barn_wood_trapdoor_item", regKey -> new BlockItem(ButchercraftBlocks.BARN_WOOD_TRAPDOOR.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> BARN_WOOD_FENCE_ITEM = ITEMS.register("barn_wood_fence_item", regKey -> new BlockItem(ButchercraftBlocks.BARN_WOOD_FENCE.get(), new Item.Properties().setId(regKey)));
	public static final RegistrySupplier<BlockItem> BARN_WOOD_FENCE_GATE_ITEM = ITEMS.register("barn_wood_fence_gate_item", regKey -> new BlockItem(ButchercraftBlocks.BARN_WOOD_FENCE_GATE.get(), new Item.Properties().setId(regKey)));

	public static final RegistrySupplier<BlockItem> TRIMMED_BARN_WOOD_ITEM = ITEMS.register("trimmed_barn_wood_item", regKey -> new BlockItem(ButchercraftBlocks.TRIMMED_BARN_WOOD_BLOCK.get(), new Item.Properties().setId(regKey)));

	public static final RegistrySupplier<Item> EAR = ITEMS.register("ear", regKey -> new WolfFoodSpecialItem(new Item.Properties().setId(regKey), MobEffects.STRENGTH));
	public static final RegistrySupplier<Item> HOOF = ITEMS.register("hoof", regKey -> new WolfFoodSpecialItem(new Item.Properties().setId(regKey), MobEffects.SPEED));
	public static final RegistrySupplier<Item> SNOUT = ITEMS.register("snout", regKey -> new WolfFoodSpecialItem(new Item.Properties().setId(regKey), MobEffects.ABSORPTION));
	public static final RegistrySupplier<Item> CHICKEN_FOOT = ITEMS.register("chicken_foot", regKey -> new WolfFoodSpecialItem(new Item.Properties().setId(regKey), MobEffects.SLOW_FALLING));

}
