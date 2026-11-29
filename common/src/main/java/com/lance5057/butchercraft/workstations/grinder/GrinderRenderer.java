package com.lance5057.butchercraft.workstations.grinder;

import java.util.ArrayList;
import java.util.List;

import org.joml.Quaternionf;

import com.lance5057.butchercraft.client.rendering.RenderUtil;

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
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

// 26.1 渲染改为 State-Based 体系. 原 grinder_handle standalone block model 渲染暂未移植.
public class GrinderRenderer implements BlockEntityRenderer<GrinderBlockEntity, GrinderRenderer.RenderState> {
	private final ItemModelResolver itemModelResolver;

	public GrinderRenderer(BlockEntityRendererProvider.Context cxt) {
		this.itemModelResolver = cxt.itemModelResolver();
	}

	public static class RenderState extends BlockEntityRenderState {
		public float facingYaw = 0;
		public boolean facingInvalid = true;
		public ItemStackRenderState input = new ItemStackRenderState();
		public ItemStackRenderState tip = new ItemStackRenderState();
		public ItemStackRenderState casing = new ItemStackRenderState();
		public float grind;
		public float maxGrind;
	}

	@Override
	public RenderState createRenderState() {
		return new RenderState();
	}

	@Override
	public void extractRenderState(GrinderBlockEntity blockEntity, RenderState state, float partialTicks,
			Vec3 cameraPosition, ModelFeatureRenderer.CrumblingOverlay breakProgress) {
		BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
		Level level = blockEntity.getLevel();
		if (level == null)
			return;

		state.grind = blockEntity.getGrind();
		state.maxGrind = blockEntity.getMaxGrind();

		this.itemModelResolver.updateForTopItem(state.input, blockEntity.getHandler().getStackInSlot(0),
				ItemDisplayContext.GROUND, level, null, 0);
		this.itemModelResolver.updateForTopItem(state.tip, blockEntity.getHandler().getStackInSlot(1),
				ItemDisplayContext.GROUND, level, null, 1);
		this.itemModelResolver.updateForTopItem(state.casing, blockEntity.getHandler().getStackInSlot(2),
				ItemDisplayContext.GROUND, level, null, 2);
	}

	@Override
	public void submit(RenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector,
			CameraRenderState camera) {
		float g = state.grind;
		float mg = state.maxGrind;
		float t = mg == 0 ? 1 : -0.3f / (mg);

		submitRotatedItem(state, poseStack, submitNodeCollector, state.input, 0.5, 1.5 + (g * t), 0.175, 0, 90, 0, 1, 1, 1);
		submitRotatedItem(state, poseStack, submitNodeCollector, state.tip, 0.5, 1.22, 0.925, 90, 0, 0, 1, 1, 1);
		submitRotatedItem(state, poseStack, submitNodeCollector, state.casing, 0.5, 1.11, 0.9 - (g * t), 0, 90, 0, 1, 1, 2.1f);
	}

	private void submitRotatedItem(RenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector,
			ItemStackRenderState item, double xt, double yt, double zt, float xr, float yr, float zr, float xs,
			float ys, float zs) {
		if (item.isEmpty())
			return;
		poseStack.pushPose();
		poseStack.translate(0.5f, -1, 0.5f);

		Quaternionf q = RenderUtil.createQuaternion(-90, 0, 0, true);
		poseStack.mulPose(q);
		poseStack.translate(-0.5f, 0, -0.5f);

		poseStack.translate(xt, yt, zt);
		poseStack.mulPose(RenderUtil.createQuaternion(xr, yr, zr, true));
		poseStack.scale(xs, ys, zs);
		item.submit(poseStack, submitNodeCollector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
		poseStack.popPose();
	}
}
