package dev.foxatme.placement.util.inventory;

import net.minecraft.client.player.LocalPlayer;

public interface SlotStrategy {
    int select(LocalPlayer player, SlotContext context);
}