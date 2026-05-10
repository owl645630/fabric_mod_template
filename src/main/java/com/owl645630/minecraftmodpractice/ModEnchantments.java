package com.owl645630.minecraftmodpractice;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

public final class ModEnchantments {
	public static final ResourceKey<Enchantment> STORMBITE = ResourceKey.create(
		Registries.ENCHANTMENT,
		Identifier.fromNamespaceAndPath(MinecraftModPractice.MOD_ID, "stormbite")
	);

	private ModEnchantments() {
	}

	public static void registerModEnchantments() {
		ServerLivingEntityEvents.AFTER_DAMAGE.register((victim, source, baseDamageTaken, damageTaken, blocked) -> {
			if (blocked || damageTaken <= 0.0F) {
				return;
			}

			spawnStormbiteParticles(victim, source);
		});

		ServerLivingEntityEvents.AFTER_DEATH.register(ModEnchantments::spawnStormbiteParticles);
	}

	private static void spawnStormbiteParticles(LivingEntity victim, DamageSource source) {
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

		MinecraftModPractice.LOGGER.info(
			"Stormbite hit event: attacker={} victim={} weapon={}",
			attacker.getName().getString(),
			victim.getName().getString(),
			weaponStack.getItem()
		);

		if (!weaponStack.is(ModItems.SKYSTEEL_SWORD)) {
			return;
		}

		int stormbiteLevel = EnchantmentHelper.getItemEnchantmentLevel(getStormbite(serverLevel), weaponStack);
		String debugMessage = "Stormbite hit detected! level=" + stormbiteLevel;
		MinecraftModPractice.LOGGER.info(
			"{} attacker={} victim={}",
			debugMessage,
			attacker.getName().getString(),
			victim.getName().getString()
		);

		if (attacker instanceof ServerPlayer player) {
			player.sendSystemMessage(Component.literal(debugMessage));
		}

		MinecraftModPractice.LOGGER.info("Stormbite level detected: {}", stormbiteLevel);

		if (stormbiteLevel <= 0) {
			return;
		}

		int particleCount = 6 + stormbiteLevel * 3;
		MinecraftModPractice.LOGGER.info("Spawning Stormbite particles. count={}", particleCount);

		serverLevel.sendParticles(
			ModParticles.STORMBITE_PARTICLE,
			victim.getX(),
			victim.getY() + victim.getBbHeight() * 0.5D,
			victim.getZ(),
			particleCount,
			victim.getBbWidth() * 0.25D,
			victim.getBbHeight() * 0.3D,
			victim.getBbWidth() * 0.25D,
			0.02D
		);

		// Temporary vanilla particle fallback for debugging the combat path.
		serverLevel.sendParticles(
			ParticleTypes.ELECTRIC_SPARK,
			victim.getX(),
			victim.getY() + victim.getBbHeight() * 0.5D,
			victim.getZ(),
			2 + stormbiteLevel,
			victim.getBbWidth() * 0.25D,
			victim.getBbHeight() * 0.3D,
			victim.getBbWidth() * 0.25D,
			0.02D
		);
	}

	private static Holder<Enchantment> getStormbite(ServerLevel serverLevel) {
		return serverLevel.registryAccess()
			.lookupOrThrow(Registries.ENCHANTMENT)
			.getOrThrow(STORMBITE);
	}
}
