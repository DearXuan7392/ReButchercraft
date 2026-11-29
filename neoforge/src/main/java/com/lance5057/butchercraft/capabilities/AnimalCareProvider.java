package com.lance5057.butchercraft.capabilities;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import com.lance5057.butchercraft.Butchercraft;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.animal.cow.Cow;
import net.neoforged.neoforge.capabilities.EntityCapability;
import net.neoforged.neoforge.capabilities.ICapabilityProvider;

// 26.1: INBTSerializable 移除, NBT 序列化由注册方处理
public class AnimalCareProvider implements ICapabilityProvider<Cow, Void, AnimalCare> {

	public static final EntityCapability<AnimalCare, Void> CARE = EntityCapability.createVoid(
			Identifier.fromNamespaceAndPath(Butchercraft.MOD_ID, "animalcare"),
			AnimalCare.class
	);

	private AnimalCare AnimalCare = null;

	@Nullable
	@Override
	public AnimalCare getCapability(Cow cow, Void ctx) {
		return createAnimalCare();
	}

	@NonNull
	private AnimalCare createAnimalCare() {
		if (AnimalCare == null) {
			AnimalCare = new AnimalCare();
		}
		return AnimalCare;
	}

	public CompoundTag serializeNBT(HolderLookup.Provider provider) {
		CompoundTag nbt = new CompoundTag();
		createAnimalCare().saveNBTData(nbt);
		return nbt;
	}

	public void deserializeNBT(HolderLookup.Provider provider, CompoundTag nbt) {
		createAnimalCare().loadNBTData(nbt);
	}
}
