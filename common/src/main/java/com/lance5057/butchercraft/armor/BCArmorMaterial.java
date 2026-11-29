package com.lance5057.butchercraft.armor;

import java.util.Map;

import com.lance5057.butchercraft.Butchercraft;

import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

// 26.1 中 ArmorMaterial 是普通数据 record, 不再注册到注册表
public class BCArmorMaterial {
	private static final Map<ArmorType, Integer> ONE = Map.of(ArmorType.HELMET, 1, ArmorType.CHESTPLATE, 1,
			ArmorType.LEGGINGS, 1, ArmorType.BOOTS, 1, ArmorType.BODY, 1);

	private static ResourceKey<EquipmentAsset> asset(String name) {
		return ResourceKey.create(EquipmentAssets.ROOT_ID,
				Identifier.fromNamespaceAndPath(Butchercraft.MOD_ID, name));
	}

	public static final ArmorMaterial WOOL = new ArmorMaterial(5, ONE, 5,
			SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F, ItemTags.REPAIRS_LEATHER_ARMOR, asset("wool"));
	public static final ArmorMaterial PAPER = new ArmorMaterial(5, ONE, 10,
			SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F, ItemTags.REPAIRS_LEATHER_ARMOR, asset("paper"));
	public static final ArmorMaterial BUNNY_BLACK = new ArmorMaterial(5, ONE, 10,
			SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F, ItemTags.REPAIRS_LEATHER_ARMOR, asset("bunny_black"));
	public static final ArmorMaterial BUNNY_BROWN = new ArmorMaterial(5, ONE, 10,
			SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F, ItemTags.REPAIRS_LEATHER_ARMOR, asset("bunny_brown"));
	public static final ArmorMaterial BUNNY_SPLOTCHED = new ArmorMaterial(5, ONE, 10,
			SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F, ItemTags.REPAIRS_LEATHER_ARMOR, asset("bunny_splotched"));
	public static final ArmorMaterial BUNNY_GOLD = new ArmorMaterial(5, ONE, 10,
			SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F, ItemTags.REPAIRS_LEATHER_ARMOR, asset("bunny_gold"));
	public static final ArmorMaterial BUNNY_SALT = new ArmorMaterial(5, ONE, 10,
			SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F, ItemTags.REPAIRS_LEATHER_ARMOR, asset("bunny_salt"));
	public static final ArmorMaterial BUNNY_WHITE = new ArmorMaterial(5, ONE, 10,
			SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F, ItemTags.REPAIRS_LEATHER_ARMOR, asset("bunny_white"));
	public static final ArmorMaterial PIG_HOOD = new ArmorMaterial(5, ONE, 10,
			SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F, ItemTags.REPAIRS_LEATHER_ARMOR, asset("pig_hood"));
	public static final ArmorMaterial GOAT_HOOD = new ArmorMaterial(5, ONE, 10,
			SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F, ItemTags.REPAIRS_LEATHER_ARMOR, asset("goat_hood"));
	public static final ArmorMaterial COW_HOOD = new ArmorMaterial(5, ONE, 10,
			SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F, ItemTags.REPAIRS_LEATHER_ARMOR, asset("cow_hood"));
	public static final ArmorMaterial SHEEP_HOOD = new ArmorMaterial(5, ONE, 10,
			SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F, ItemTags.REPAIRS_LEATHER_ARMOR, asset("sheep_hood"));
	public static final ArmorMaterial CHICKEN_MASK = new ArmorMaterial(5, ONE, 10,
			SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F, ItemTags.REPAIRS_LEATHER_ARMOR, asset("chicken_mask"));
}
