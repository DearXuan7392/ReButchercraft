package com.lance5057.butchercraft.items;

import net.minecraft.world.item.Item;

// 26.1 移除了 SwordItem, 刀具属性通过 Item.Properties.sword(ToolMaterial, ...) 在注册处设置
public class KnifeItem extends Item {

	public KnifeItem(Properties builderIn) {
		super(builderIn);
	}
}
