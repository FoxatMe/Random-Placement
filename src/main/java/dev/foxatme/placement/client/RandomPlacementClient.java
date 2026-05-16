package dev.foxatme.placement.client;

import dev.foxatme.placement.config.Config;
import dev.foxatme.placement.util.KeyMappings;
import net.fabricmc.api.ClientModInitializer;

public class RandomPlacementClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        Config.load();

        KeyMappings.register();

        OverlayRenderer.register();
    }
}