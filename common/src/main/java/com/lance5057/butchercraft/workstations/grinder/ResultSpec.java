package com.lance5057.butchercraft.workstations.grinder;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.Ingredient;

// 26.1: result 以 id/count 序列化, 避免 datapack 解析期构造 ItemStack 触发组件绑定校验
public record ResultSpec(Identifier id, int count) {
	public static final MapCodec<ResultSpec> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
			Identifier.CODEC.fieldOf("id").forGetter(ResultSpec::id),
			Codec.INT.optionalFieldOf("count", 1).forGetter(ResultSpec::count)
	).apply(inst, ResultSpec::new));

	public static final StreamCodec<RegistryFriendlyByteBuf, ResultSpec> STREAM_CODEC = StreamCodec.of(
			(buffer, spec) -> {
				buffer.writeIdentifier(spec.id());
				ByteBufCodecs.VAR_INT.encode(buffer, spec.count());
			},
			buffer -> new ResultSpec(buffer.readIdentifier(), ByteBufCodecs.VAR_INT.decode(buffer)));
}
