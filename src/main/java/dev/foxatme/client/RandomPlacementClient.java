package dev.foxatme.client;

import dev.foxatme.config.Config;
import dev.foxatme.util.KeyMappings;
import net.fabricmc.api.ClientModInitializer;

public class RandomPlacementClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        Config.load();

        KeyMappings.register();

        OverlayRenderer.register();
    }
}