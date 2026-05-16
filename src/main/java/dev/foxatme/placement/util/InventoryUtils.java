package dev.foxatme.placement.util;

import dev.foxatme.placement.config.Config;
import dev.foxatme.placement.util.inventory.*;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.BlockItem;

import java.util.ArrayList;
import java.util.List;

public class InventoryUtils {

    private static final SlotContext context = new SlotContext();

    private static final SlotStrategy RANDOM = new RandomStrategy();
    private static final SlotStrategy SMART = new SmartStrategy();
    private static final SlotStrategy CUSTOM = new CustomStrategy();
    private static final SlotStrategy PATTERN = new PatternStrategy();

    public static int getNextSlot(LocalPlayer player) {

        if (!Config.enabled || !Config.randomModeEnabled) {
            return findFirstBlock(player);
        }

        context.slots = collect(player);

        if (context.slots.isEmpty()) return -1;

        return switch (Config.placementMode) {
            case RANDOM -> RANDOM.select(player, context);
            case SMART -> SMART.select(player, context);
            case CUSTOM -> CUSTOM.select(player, context);
            case PATTERN -> PATTERN.select(player, context);
        };
    }

    private static List<Integer> collect(LocalPlayer player) {

        List<Integer> slots = new ArrayList<>();

        for (int i = 0; i < 9; i++) {
            if (player.getInventory().getItem(i).getItem() instanceof BlockItem) {
                slots.add(i);
            }
        }

        return slots;
    }

    private static int findFirstBlock(LocalPlayer player) {

        for (int i = 0; i < 9; i++) {
            if (player.getInventory().getItem(i).getItem() instanceof BlockItem) {
                return i;
            }
        }

        return -1;
    }
}