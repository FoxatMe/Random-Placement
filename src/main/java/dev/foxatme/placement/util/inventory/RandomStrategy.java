package dev.foxatme.placement.util.inventory;

import net.minecraft.client.player.LocalPlayer;

public class RandomStrategy implements SlotStrategy {

    @Override
    public int select(LocalPlayer player, SlotContext ctx) {

        int slot = ctx.slots.get(ctx.random.nextInt(ctx.slots.size()));
        ctx.push(slot);

        return slot;
    }
}