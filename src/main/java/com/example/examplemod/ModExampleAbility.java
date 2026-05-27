package com.example.examplemod;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

public final class ModExampleAbility {
	// Template example: data-driven enchantment backed by server state and a client keybind packet.
	public static final ResourceKey<Enchantment> EXAMPLE_ABILITY = ResourceKey.create(
		Registries.ENCHANTMENT,
		Identifier.fromNamespaceAndPath(ExampleMod.MOD_ID, "example_ability")
	);

	private static final int COOLDOWN_TICKS = 20 * 20;
	private static final Set<UUID> CHARGED_PLAYERS = new HashSet<>();
	private static final Map<UUID, Long> COOLDOWN_END_TICKS = new HashMap<>();

	private ModExampleAbility() {
	}

	public static void registerModExampleAbility() {
		PayloadTypeRegistry.playC2S().register(
			ExampleAbilityActivationPayload.ID,
			ExampleAbilityActivationPayload.CODEC
		);

		ServerPlayNetworking.registerGlobalReceiver(ExampleAbilityActivationPayload.ID, (payload, context) ->
			tryChargeSword(context.player(), context.server().getTickCount())
		);

		ServerLivingEntityEvents.AFTER_DAMAGE.register((victim, source, baseDamageTaken, damageTaken, blocked) -> {
			if (blocked || damageTaken <= 0.0F) {
				return;
			}

			tryConsumeChargeOnHit(victim, source);
		});

		ServerLivingEntityEvents.AFTER_DEATH.register(ModExampleAbility::tryConsumeChargeOnHit);

		ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> clearPlayerState(handler.player.getUUID()));
	}

	private static void tryChargeSword(ServerPlayer player, long currentTick) {
		ItemStack weaponStack = player.getMainHandItem();

		if (weaponStack == null || weaponStack.isEmpty()) {
			return;
		}

		if (!weaponStack.is(ModItems.EXAMPLE_SWORD)) {
			return;
		}

		if (EnchantmentHelper.getItemEnchantmentLevel(getExampleAbility((ServerLevel) player.level()), weaponStack) <= 0) {
			return;
		}

		UUID playerId = player.getUUID();

		if (CHARGED_PLAYERS.contains(playerId)) {
			sendActionBar(player, "Example Ability already charged");
			return;
		}

		long remainingTicks = getRemainingCooldownTicks(playerId, currentTick);

		if (remainingTicks > 0) {
			int remainingSeconds = (int) ((remainingTicks + 19L) / 20L);
			sendActionBar(player, "Example Ability cooldown: " + remainingSeconds + "s");
			return;
		}

		COOLDOWN_END_TICKS.remove(playerId);
		CHARGED_PLAYERS.add(playerId);
		sendActionBar(player, "Example Ability charged");
	}

	private static void tryConsumeChargeOnHit(LivingEntity victim, DamageSource source) {
		if (!(victim.level() instanceof ServerLevel serverLevel)) {
			return;
		}

		if (!(source.getEntity() instanceof ServerPlayer player)) {
			return;
		}

		UUID playerId = player.getUUID();

		if (!CHARGED_PLAYERS.contains(playerId)) {
			return;
		}

		ItemStack weaponStack = source.getWeaponItem();

		if (weaponStack == null || weaponStack.isEmpty()) {
			if (source.getDirectEntity() != player) {
				return;
			}

			weaponStack = player.getMainHandItem();
		}

		if (weaponStack == null || weaponStack.isEmpty()) {
			return;
		}

		if (!weaponStack.is(ModItems.EXAMPLE_SWORD)) {
			return;
		}

		if (EnchantmentHelper.getItemEnchantmentLevel(getExampleAbility(serverLevel), weaponStack) <= 0) {
			return;
		}

		LightningBolt lightningBolt = EntityType.LIGHTNING_BOLT.create(serverLevel, EntitySpawnReason.TRIGGERED);

		if (lightningBolt == null) {
			return;
		}

		lightningBolt.setPos(victim.getX(), victim.getY(), victim.getZ());
		lightningBolt.setCause(player);

		if (!serverLevel.addFreshEntity(lightningBolt)) {
			return;
		}

		CHARGED_PLAYERS.remove(playerId);
		COOLDOWN_END_TICKS.put(playerId, (long) serverLevel.getServer().getTickCount() + COOLDOWN_TICKS);
	}

	private static long getRemainingCooldownTicks(UUID playerId, long currentTick) {
		return Math.max(0L, COOLDOWN_END_TICKS.getOrDefault(playerId, 0L) - currentTick);
	}

	private static Holder<Enchantment> getExampleAbility(ServerLevel serverLevel) {
		return serverLevel.registryAccess()
			.lookupOrThrow(Registries.ENCHANTMENT)
			.getOrThrow(EXAMPLE_ABILITY);
	}

	private static void sendActionBar(ServerPlayer player, String message) {
		player.sendSystemMessage(Component.literal(message), true);
	}

	private static void clearPlayerState(UUID playerId) {
		CHARGED_PLAYERS.remove(playerId);
		COOLDOWN_END_TICKS.remove(playerId);
	}
}
