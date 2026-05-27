package com.example.examplemod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

public class ExampleModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// Template example: client-only particle factory registration.
		ParticleFactoryRegistry.getInstance().register(
			ModParticles.EXAMPLE_PARTICLE,
			sprites -> (type, level, x, y, z, xd, yd, zd, random) ->
				new ExampleParticle(level, x, y, z, xd, yd, zd, sprites)
		);
		ModExampleAbilityClient.registerModExampleAbilityClient();

		// Template example: tooltips are drawn on the client, so this callback belongs here.
		ItemTooltipCallback.EVENT.register((stack, tooltipContext, tooltipType, lines) -> {
			if (stack.is(ModItems.EXAMPLE_SWORD)) {
				lines.add(Component.literal("Template example sword").withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD));
			}
		});
	}
}
