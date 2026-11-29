package com.lance5057.butchercraft.workstations.hook;

import java.util.ArrayList;
import java.util.List;

import org.joml.Quaternionf;

import com.lance5057.butchercraft.client.rendering.RenderUtil;
import com.lance5057.butchercraft.client.rendering.animation.floats.AnimationFloatTransform;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.phys.Vec3;

// 26.1 渲染改为 State-Based 体系. 原 standalone block model 渲染暂未移植, 仅渲染物品模型.
public class MeatHookRenderer implements BlockEntityRenderer<MeatHookBlockEntity, MeatHookRenderer.RenderState> {
	private final ItemModelResolver itemModelResolver;

	public MeatHookRenderer(BlockEntityRendererProvider.Context cxt) {
		this.itemModelResolver = cxt.itemModelResolver();
	}

	public static class RenderState extends BlockEntityRenderState {
		public float facingYaw = 0;
		public boolean facingInvalid = true;
		public List<RenderItem> items = List.of();
		public float timer;
	}

	public record RenderItem(ItemStackRenderState state, AnimationFloatTransform transform) {
	}

	@Override
	public RenderState createRenderState() {
		return new RenderState();
	}

	@Override
	public void extractRenderState(MeatHookBlockEntity blockEntity, RenderState state, float partialTicks,
			Vec3 cameraPosition, ModelFeatureRenderer.CrumblingOverlay breakProgress) {
		BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
		Level level = blockEntity.getLevel();
		if (level == null)
			return;
		state.timer = (level.getGameTime() % 100000) + partialTicks;

		List<RenderItem> items = new ArrayList<>();
		blockEntity.getCurrentTool().ifPresent(animatedRecipeItemUse -> animatedRecipeItemUse.model().forEach(b -> {
			if (b.isBlock())
				return; // TODO: 26.1 standalone block model 渲染待移植
			Item item = BuiltInRegistries.ITEM.get(b.rc()).map(java.util.function.Function.identity()).map(Holder::value).orElse(net.minecraft.world.item.Items.AIR);
			ItemStackRenderState rs = new ItemStackRenderState();
			this.itemModelResolver.updateForTopItem(rs, new ItemStack(item), ItemDisplayContext.FIXED, level, null, 0);
			items.add(new RenderItem(rs, b.transform()));
		}));
		state.items = items;
	}

	@Override
	public void submit(RenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector,
			CameraRenderState camera) {
		poseStack.pushPose();
		poseStack.translate(0.5f, -1, 0.5f);
		Quaternionf q = RenderUtil.createQuaternion(-90, 0, 0, true);
		poseStack.mulPose(q);
		poseStack.translate(-0.5f, 0, -0.5f);

		for (RenderItem item : state.items) {
			if (item.state().isEmpty())
				continue;
			AnimationFloatTransform t = item.transform();
			poseStack.pushPose();
			poseStack.translate(
					(t.getLocation().getX().getOffset() + t.getLocation().getX().animate(state.timer) / 16),
					(t.getLocation().getY().getOffset() + t.getLocation().getY().animate(state.timer) / 16),
					(t.getLocation().getZ().getOffset() + t.getLocation().getZ().animate(state.timer) / 16));
			poseStack.mulPose(RenderUtil.createQuaternion(
					t.getRotation().getX().getOffset() + t.getRotation().getX().animate(state.timer),
					t.getRotation().getY().getOffset() + t.getRotation().getY().animate(state.timer),
					t.getRotation().getZ().getOffset() + t.getRotation().getZ().animate(state.timer), true));
			poseStack.scale(t.getScale().getX().animate(state.timer), t.getScale().getY().animate(state.timer),
					t.getScale().getZ().animate(state.timer));
			item.state().submit(poseStack, submitNodeCollector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
			poseStack.popPose();
		}
		poseStack.popPose();
	}

	@Override
	public boolean shouldRenderOffScreen() {
		return true;
	}

	@Override
	public boolean shouldRender(MeatHookBlockEntity blockEntity, Vec3 cameraPosition) {
		return true;
	}
}
