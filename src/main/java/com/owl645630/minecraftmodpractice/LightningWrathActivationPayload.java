package com.owl645630.minecraftmodpractice;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record LightningWrathActivationPayload() implements CustomPacketPayload {
	public static final LightningWrathActivationPayload INSTANCE = new LightningWrathActivationPayload();
	public static final Type<LightningWrathActivationPayload> ID =
		new Type<>(Identifier.fromNamespaceAndPath(
			MinecraftModPractice.MOD_ID,
			"activate_lightnings_wrath"
		));
	public static final StreamCodec<RegistryFriendlyByteBuf, LightningWrathActivationPayload> CODEC =
		StreamCodec.unit(INSTANCE);

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return ID;
	}
}
