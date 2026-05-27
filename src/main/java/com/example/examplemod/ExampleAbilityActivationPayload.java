package com.example.examplemod;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record ExampleAbilityActivationPayload() implements CustomPacketPayload {
	public static final ExampleAbilityActivationPayload INSTANCE = new ExampleAbilityActivationPayload();
	public static final Type<ExampleAbilityActivationPayload> ID =
		new Type<>(Identifier.fromNamespaceAndPath(
			ExampleMod.MOD_ID,
			"activate_example_ability"
		));
	public static final StreamCodec<RegistryFriendlyByteBuf, ExampleAbilityActivationPayload> CODEC =
		StreamCodec.unit(INSTANCE);

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return ID;
	}
}
