package com.owl645630.minecraftmodpractice;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public final class ModLightningWrathClient {
	private static final KeyMapping CHARGE_LIGHTNINGS_WRATH_KEY = KeyBindingHelper.registerKeyBinding(
		new KeyMapping(
			"key.minecraft-mod-practice.charge_lightnings_wrath",
			InputConstants.Type.KEYSYM,
			GLFW.GLFW_KEY_B,
			KeyMapping.Category.GAMEPLAY
		)
	);

	private ModLightningWrathClient() {
	}

	public static void registerModLightningWrathClient() {
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (CHARGE_LIGHTNINGS_WRATH_KEY.consumeClick()) {
				if (client.player != null) {
					ClientPlayNetworking.send(LightningWrathActivationPayload.INSTANCE);
				}
			}
		});
	}
}
