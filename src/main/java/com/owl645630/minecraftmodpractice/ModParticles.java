package com.owl645630.minecraftmodpractice;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public final class ModParticles {
	public static final SimpleParticleType STORMBITE_PARTICLE = Registry.register(
		BuiltInRegistries.PARTICLE_TYPE,
		Identifier.fromNamespaceAndPath(MinecraftModPractice.MOD_ID, "stormbite_particle"),
		FabricParticleTypes.simple()
	);

	private ModParticles() {
	}

	public static void registerModParticles() {
		MinecraftModPractice.LOGGER.info("Registered particle type: {}", STORMBITE_PARTICLE);
	}
}
