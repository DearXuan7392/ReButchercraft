package com.lance5057.butchercraft.client.rendering;

import org.joml.Quaternionf;

import net.minecraft.util.Mth;

public class RenderUtil {

	public static Quaternionf createQuaternion(float x, float y, float z, boolean degrees) {
		if (degrees) {
			x *= (float) (Math.PI / 180.0);
			y *= (float) (Math.PI / 180.0);
			z *= (float) (Math.PI / 180.0);
		}

		float f = Mth.sin(0.5F * x);
		float g = Mth.cos(0.5F * x);
		float h = Mth.sin(0.5F * y);
		float i = Mth.cos(0.5F * y);
		float j = Mth.sin(0.5F * z);
		float k = Mth.cos(0.5F * z);

		return new Quaternionf(
				f * i * k + g * h * j,
				g * h * k - f * i * j,
				f * h * k + g * i * j,
				g * i * k - f * h * j
		);
	}
}
