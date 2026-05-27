package com.example.examplemod;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public final class ModParticles {
	public static final SimpleParticleType EXAMPLE_PARTICLE = Registry.register(
		BuiltInRegistries.PARTICLE_TYPE,
		Identifier.fromNamespaceAndPath(ExampleMod.MOD_ID, "example_particle"),
		FabricParticleTypes.simple()
	);

	private ModParticles() {
	}

	public static void registerModParticles() {
	}
}
