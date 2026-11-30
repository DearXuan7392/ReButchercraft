package com.lance5057.butchercraft;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.lance5057.butchercraft.entity.ButchercraftVillagers;

// 此类属于 common 项目, 意味着它在所有支持的加载器之间共享.
// 此处编写的代码只能导入和访问原版代码库与跨平台桥.
public class Butchercraft {

	public final static String MOD_ID = "butchercraft";
	public static final String VERSION = "3.0";

	public static final Logger logger = LoggerFactory.getLogger(MOD_ID);

	/** 各端入口在生命周期初始化阶段调用. */
	public static void init() {
		ButchercraftBlocks.setup();
		ButchercraftVillagers.fillTradeData();
	}

	/** 触发所有注册类的静态初始化, 确保注册桥收集到全部条目. */
	@SuppressWarnings("unused")
	public static void touchRegistrars() {
		var ignore1 = ButchercraftBlocks.BLOCKS;
		var ignore2 = ButchercraftItems.ITEMS;
		var ignore3 = ButchercraftCreativeTabs.CREATIVE_MODE_TABS;
		var ignore4 = ButchercraftBlockEntities.BLOCK_ENTITIES;
		var ignore5 = ButchercraftRecipes.RECIPE_TYPES;
		var ignore6 = ButchercraftRecipeSerializers.RECIPE_SERIALIZERS;
		var ignore7 = ButchercraftMobEffects.BLOODY;
		var ignore8 = ButchercraftVillagers.POI_TYPES;
		var ignore9 = ButchercraftVillagers.PROFESSIONS;
	}

	/** 客户端初始化, 由各端客户端入口调用. */
	public static void clientInit() {
		ButchercraftVillagers.fillTradeData();
	}
}
