package com.owl645630.minecraftmodpractice;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.SimpleAnimatedParticle;
import net.minecraft.client.particle.SpriteSet;

public class StormbiteParticle extends SimpleAnimatedParticle {
	private static boolean loggedFirstCreation = false;

	public StormbiteParticle(ClientLevel level, double x, double y, double z, double xd, double yd, double zd, SpriteSet sprites) {
		super(level, x, y, z, sprites, 1.0F);

		this.friction = 0.88F;
		this.gravity = 0.02F;
		this.hasPhysics = false;
		this.quadSize *= 0.75F;
		this.setLifetime(10 + this.random.nextInt(6));
		this.setParticleSpeed(xd * 0.35D, yd * 0.35D + 0.02D, zd * 0.35D);
		this.setColor(0.62F, 0.84F, 1.0F);
		this.setFadeColor(0xEAF8FF);
		this.setSpriteFromAge(sprites);

		if (!loggedFirstCreation) {
			loggedFirstCreation = true;
			MinecraftModPractice.LOGGER.info("Created first Stormbite particle on the client.");
		}
	}
}
