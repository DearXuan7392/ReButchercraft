package com.lance5057.butchercraft;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

import com.lance5057.butchercraft.platform.Registrar;
import com.lance5057.butchercraft.platform.RegistrySupplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * 创造模式标签页: 注册与填充逻辑的跨平台公共部分.
 * 各端只保留接口适配 (NeoForge: BuildCreativeModeTabContentsEvent, Fabric: CreativeModeTabEvents),
 * 通过 {@code Consumer<ItemStack>} 将本类的填充逻辑接入对应回调.
 */
public class ButchercraftCreativeTabs {

	public static final Registrar<CreativeModeTab> CREATIVE_MODE_TABS = new Registrar<>(Registries.CREATIVE_MODE_TAB);

	public static final RegistrySupplier<CreativeModeTab> BUTCHER_TAB = CREATIVE_MODE_TABS.register("items",
			regKey -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
					.title(Component.translatable("itemGroup.butchercraft.items"))
					.icon(() -> new ItemStack(ButchercraftItems.BUTCHER_KNIFE.get()))
					.build());

	/** 原版功能方块页追加的头颅物品. */
	private static final List<? extends Supplier<Item>> SKULL_ITEMS = List.of(
			ButchercraftItems.COW_HEAD_ITEM, ButchercraftItems.COW_SKULL_HEAD_ITEM,
			ButchercraftItems.SHEEP_HEAD_ITEM, ButchercraftItems.SHEEP_SKULL_HEAD_ITEM,
			ButchercraftItems.PIG_HEAD_ITEM, ButchercraftItems.PIG_SKULL_HEAD_ITEM,
			ButchercraftItems.GOAT_HEAD_ITEM, ButchercraftItems.GOAT_SKULL_HEAD_ITEM,
			ButchercraftItems.CHICKEN_HEAD_ITEM, ButchercraftItems.CHICKEN_SKULL_HEAD_ITEM,
			ButchercraftItems.RABBIT_BROWN_HEAD_ITEM, ButchercraftItems.RABBIT_BLACK_HEAD_ITEM,
			ButchercraftItems.RABBIT_GOLD_HEAD_ITEM, ButchercraftItems.RABBIT_SALT_HEAD_ITEM,
			ButchercraftItems.RABBIT_SPLOTCHED_HEAD_ITEM, ButchercraftItems.RABBIT_WHITE_HEAD_ITEM,
			ButchercraftItems.RABBIT_SKULL_HEAD_ITEM);

	/** 屠宰工艺标签页: 全部注册物品. */
	public static void acceptTabItems(Consumer<ItemStack> output) {
		ButchercraftItems.ITEMS.entries().forEach(sup -> output.accept(new ItemStack(sup.get())));
	}

	/** 原版功能方块页: 头颅物品. */
	public static void acceptSkullItems(Consumer<ItemStack> output) {
		SKULL_ITEMS.forEach(sup -> output.accept(new ItemStack(sup.get())));
	}
}
