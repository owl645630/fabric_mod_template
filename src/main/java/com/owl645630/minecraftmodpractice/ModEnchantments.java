package com.owl645630.minecraftmodpractice;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public final class ModEnchantments {
	private ModEnchantments() {
	}

	public static void registerModEnchantments() {
		ServerLivingEntityEvents.AFTER_DAMAGE.register((victim, source, baseDamageTaken, damageTaken, blocked) -> {
			if (blocked || damageTaken <= 0.0F) {
				return;
			}

			spawnSkysteelHitParticles(victim, source);
		});

		ServerLivingEntityEvents.AFTER_DEATH.register(ModEnchantments::spawnSkysteelHitParticles);
	}

	private static void spawnSkysteelHitParticles(LivingEntity victim, DamageSource source) {
		if (!(victim.level() instanceof ServerLevel serverLevel)) {
			return;
		}

		if (!(source.getEntity() instanceof LivingEntity attacker)) {
			return;
		}

		ItemStack weaponStack = source.getWeaponItem();

		if (weaponStack == null || weaponStack.isEmpty()) {
			weaponStack = attacker.getMainHandItem();
		}

		if (weaponStack == null || weaponStack.isEmpty()) {
			return;
		}

		if (!weaponStack.is(ModItems.SKYSTEEL_SWORD)) {
			return;
		}

		serverLevel.sendParticles(
			ModParticles.STORMBITE_PARTICLE,
			victim.getX(),
			victim.getY() + victim.getBbHeight() * 0.5D,
			victim.getZ(),
			2,
			victim.getBbWidth() * 0.12D,
			victim.getBbHeight() * 0.15D,
			victim.getBbWidth() * 0.12D,
			0.01D
		);
	}
}
