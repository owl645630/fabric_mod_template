package com.owl645630.minecraftmodpractice;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Items;

public class MinecraftModPracticeClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ParticleFactoryRegistry.getInstance().register(
			ModParticles.STORMBITE_PARTICLE,
			sprites -> (type, level, x, y, z, xd, yd, zd, random) ->
				new StormbiteParticle(level, x, y, z, xd, yd, zd, sprites)
		);
		MinecraftModPractice.LOGGER.info("Registered client particle factory for Stormbite.");

		// Tooltips are drawn on the client, so this callback belongs in client code.
		ItemTooltipCallback.EVENT.register((stack, tooltipContext, tooltipType, lines) -> {
			if (stack.is(Items.DIAMOND_AXE)) {
				lines.add(Component.literal("Very sharp thing, ouchy!").withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD));
			}
		});
	}
}
