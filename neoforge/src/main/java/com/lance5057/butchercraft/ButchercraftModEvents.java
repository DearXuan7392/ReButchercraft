package com.lance5057.butchercraft;

import com.lance5057.butchercraft.capabilities.AnimalCareProvider;
import com.lance5057.butchercraft.platform.items.BlockEntityItemHandlerAdapter;

import com.lance5057.butchercraft.ButchercraftCreativeTabs;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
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
		event.registerEntity(AnimalCareProvider.CARE, EntityTypes.COW, new AnimalCareProvider());
	}

	@SubscribeEvent
	public static void existingEntityAttributes(EntityAttributeModificationEvent event) {
		if (!event.has(EntityTypes.PIG, Attributes.ATTACK_DAMAGE)) {
			event.add(EntityTypes.PIG, Attributes.ATTACK_DAMAGE, 3);
		}
		if (!event.has(EntityTypes.COW, Attributes.ATTACK_DAMAGE)) {
			event.add(EntityTypes.COW, Attributes.ATTACK_DAMAGE, 4);
		}
		if (!event.has(EntityTypes.SHEEP, Attributes.ATTACK_DAMAGE)) {
			event.add(EntityTypes.SHEEP, Attributes.ATTACK_DAMAGE, 3);
		}
		if (!event.has(EntityTypes.GOAT, Attributes.ATTACK_DAMAGE)) {
			event.add(EntityTypes.GOAT, Attributes.ATTACK_DAMAGE, 4);
		}
		if (!event.has(EntityTypes.RABBIT, Attributes.ATTACK_DAMAGE)) {
			event.add(EntityTypes.RABBIT, Attributes.ATTACK_DAMAGE, 1);
		}
		if (!event.has(EntityTypes.CHICKEN, Attributes.ATTACK_DAMAGE)) {
			event.add(EntityTypes.CHICKEN, Attributes.ATTACK_DAMAGE, 2);
		}
	}

	@SubscribeEvent
	public static void buildContents(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
			ButchercraftCreativeTabs.acceptSkullItems(event::accept);
		}

		if (event.getTabKey() == ButchercraftCreativeTabs.BUTCHER_TAB.key()) {
			ButchercraftCreativeTabs.acceptTabItems(event::accept);
		}
	}

	// TODO(fabric): Fabric 端在 ButchercraftFabric 中通过 FabricBlockEntityType#addValidBlock 实现等效功能
	@SubscribeEvent
	public static void addSkulls(BlockEntityTypeAddBlocksEvent event) {
		event.modify(BlockEntityTypes.SKULL, ButchercraftBlocks.COW_HEAD.get(), ButchercraftBlocks.COW_SKULL_HEAD.get(),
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
