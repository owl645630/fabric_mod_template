package com.example.examplemod;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public final class ModExampleAbilityClient {
	// Template example: client keybind that sends a small custom payload to the server.
	private static final KeyMapping CHARGE_EXAMPLE_ABILITY_KEY = KeyBindingHelper.registerKeyBinding(
		new KeyMapping(
			"key.example-mod.charge_example_ability",
			InputConstants.Type.KEYSYM,
			GLFW.GLFW_KEY_B,
			KeyMapping.Category.GAMEPLAY
		)
	);

	private ModExampleAbilityClient() {
	}

	public static void registerModExampleAbilityClient() {
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (CHARGE_EXAMPLE_ABILITY_KEY.consumeClick()) {
				if (client.player != null) {
					ClientPlayNetworking.send(ExampleAbilityActivationPayload.INSTANCE);
				}
			}
		});
	}
}
