package com.lance5057.butchercraft;

import com.lance5057.butchercraft.capabilities.AnimalCareProvider;
import com.lance5057.butchercraft.platform.items.BlockEntityItemHandlerAdapter;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;

@EventBusSubscriber(modid = Butchercraft.MOD_ID)
public class ButchercraftModEvents {

	@SubscribeEvent
	public static void registerCaps(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(Capabilities.Item.BLOCK, ButchercraftBlockEntities.BUTCHER_BLOCK.get(),
				(object, context) -> new BlockEntityItemHandlerAdapter(object.getHandler()));
		event.registerBlockEntity(Capabilities.Item.BLOCK, ButchercraftBlockEntities.GRINDER.get(),
				(object, context) -> new BlockEntityItemHandlerAdapter(object.getHandler()));
		event.registerBlockEntity(Capabilities.Item.BLOCK, ButchercraftBlockEntities.MEAT_HOOK.get(),
				(object, context) -> new BlockEntityItemHandlerAdapter(object.getHandler()));
		event.registerEntity(AnimalCareProvider.CARE, EntityType.COW, new AnimalCareProvider());
	}

	@SubscribeEvent
	public static void existingEntityAttributes(EntityAttributeModificationEvent event) {
		if (!event.has(EntityType.PIG, Attributes.ATTACK_DAMAGE)) {
			event.add(EntityType.PIG, Attributes.ATTACK_DAMAGE, 3);
		}
		if (!event.has(EntityType.COW, Attributes.ATTACK_DAMAGE)) {
			event.add(EntityType.COW, Attributes.ATTACK_DAMAGE, 4);
		}
		if (!event.has(EntityType.SHEEP, Attributes.ATTACK_DAMAGE)) {
			event.add(EntityType.SHEEP, Attributes.ATTACK_DAMAGE, 3);
		}
		if (!event.has(EntityType.GOAT, Attributes.ATTACK_DAMAGE)) {
			event.add(EntityType.GOAT, Attributes.ATTACK_DAMAGE, 4);
		}
		if (!event.has(EntityType.RABBIT, Attributes.ATTACK_DAMAGE)) {
			event.add(EntityType.RABBIT, Attributes.ATTACK_DAMAGE, 1);
		}
		if (!event.has(EntityType.CHICKEN, Attributes.ATTACK_DAMAGE)) {
			event.add(EntityType.CHICKEN, Attributes.ATTACK_DAMAGE, 2);
		}
	}

	@SubscribeEvent
	public static void buildContents(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
			event.accept(ButchercraftItems.COW_HEAD_ITEM::get);
			event.accept(ButchercraftItems.COW_SKULL_HEAD_ITEM::get);
			event.accept(ButchercraftItems.SHEEP_HEAD_ITEM::get);
			event.accept(ButchercraftItems.SHEEP_SKULL_HEAD_ITEM::get);
			event.accept(ButchercraftItems.PIG_HEAD_ITEM::get);
			event.accept(ButchercraftItems.PIG_SKULL_HEAD_ITEM::get);
			event.accept(ButchercraftItems.GOAT_HEAD_ITEM::get);
			event.accept(ButchercraftItems.GOAT_SKULL_HEAD_ITEM::get);
			event.accept(ButchercraftItems.CHICKEN_HEAD_ITEM::get);
			event.accept(ButchercraftItems.CHICKEN_SKULL_HEAD_ITEM::get);
			event.accept(ButchercraftItems.RABBIT_BROWN_HEAD_ITEM::get);
			event.accept(ButchercraftItems.RABBIT_BLACK_HEAD_ITEM::get);
			event.accept(ButchercraftItems.RABBIT_GOLD_HEAD_ITEM::get);
			event.accept(ButchercraftItems.RABBIT_SALT_HEAD_ITEM::get);
			event.accept(ButchercraftItems.RABBIT_SPLOTCHED_HEAD_ITEM::get);
			event.accept(ButchercraftItems.RABBIT_WHITE_HEAD_ITEM::get);
			event.accept(ButchercraftItems.RABBIT_SKULL_HEAD_ITEM::get);
		}

		if (event.getTabKey().identifier().getPath().equals("items") && event.getTabKey().identifier().getNamespace().equals(Butchercraft.MOD_ID)) {
			ButchercraftItems.ITEMS.entries().forEach(sup -> event.accept(new ItemStack(sup.get())));
		}
	}

	// TODO(fabric): Fabric 端在 ButchercraftFabric 中通过 FabricBlockEntityType#addValidBlock 实现等效功能
	@SubscribeEvent
	public static void addSkulls(BlockEntityTypeAddBlocksEvent event) {
		event.modify(BlockEntityType.SKULL, ButchercraftBlocks.COW_HEAD.get(), ButchercraftBlocks.COW_SKULL_HEAD.get(),
				ButchercraftBlocks.CHICKEN_HEAD.get(), ButchercraftBlocks.CHICKEN_SKULL_HEAD.get(),
				ButchercraftBlocks.SHEEP_HEAD.get(), ButchercraftBlocks.SHEEP_SKULL_HEAD.get(),
				ButchercraftBlocks.PIG_HEAD.get(), ButchercraftBlocks.PIG_SKULL_HEAD.get(),
				ButchercraftBlocks.GOAT_HEAD.get(), ButchercraftBlocks.GOAT_SKULL_HEAD.get(),
				ButchercraftBlocks.RABBIT_BLACK_HEAD.get(), ButchercraftBlocks.RABBIT_BROWN_HEAD.get(),
				ButchercraftBlocks.RABBIT_GOLD_HEAD.get(), ButchercraftBlocks.RABBIT_SALT_HEAD.get(),
				ButchercraftBlocks.RABBIT_SPLOTCHED_HEAD.get(), ButchercraftBlocks.RABBIT_WHITE_HEAD.get(),
				ButchercraftBlocks.RABBIT_SKULL_HEAD.get(), ButchercraftBlocks.COW_HEAD_WALL.get(),
				ButchercraftBlocks.COW_SKULL_HEAD_WALL.get(), ButchercraftBlocks.CHICKEN_HEAD_WALL.get(),
				ButchercraftBlocks.CHICKEN_SKULL_HEAD_WALL.get(), ButchercraftBlocks.SHEEP_HEAD_WALL.get(),
				ButchercraftBlocks.SHEEP_SKULL_HEAD_WALL.get(), ButchercraftBlocks.PIG_HEAD_WALL.get(),
				ButchercraftBlocks.PIG_SKULL_HEAD_WALL.get(), ButchercraftBlocks.GOAT_HEAD_WALL.get(),
				ButchercraftBlocks.GOAT_SKULL_HEAD_WALL.get(), ButchercraftBlocks.RABBIT_BLACK_HEAD_WALL.get(),
				ButchercraftBlocks.RABBIT_BROWN_HEAD_WALL.get(), ButchercraftBlocks.RABBIT_GOLD_HEAD_WALL.get(),
				ButchercraftBlocks.RABBIT_SALT_HEAD_WALL.get(), ButchercraftBlocks.RABBIT_SPLOTCHED_HEAD_WALL.get(),
				ButchercraftBlocks.RABBIT_WHITE_HEAD_WALL.get(), ButchercraftBlocks.RABBIT_SKULL_HEAD_WALL.get());
	}
}
