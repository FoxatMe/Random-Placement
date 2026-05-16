package dev.foxatme.placement.util;

import dev.foxatme.placement.config.Config;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class KeyMappings {

    private static KeyMapping toggle;

    public static void register() {

        toggle = KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.random-placement.toggle",
                        GLFW.GLFW_KEY_R,
                        KeyMapping.Category.MISC
                )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggle.consumeClick()) {
                Config.randomModeEnabled = !Config.randomModeEnabled;
                Config.save();
            }
        });
    }
}