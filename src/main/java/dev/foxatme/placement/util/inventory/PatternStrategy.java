package dev.foxatme.placement.util.inventory;

import dev.foxatme.placement.config.Config;
import net.minecraft.client.player.LocalPlayer;

import java.util.HashMap;
import java.util.Map;

public class PatternStrategy implements SlotStrategy {

    @Override
    public int select(LocalPlayer player, SlotContext ctx) {

        String p = Config.patternString;

        if (p == null || p.isEmpty()) {
            int s = ctx.slots.get(0);
            ctx.push(s);
            return s;
        }

        Map<Character, Integer> map = new HashMap<>();

        char c = 'A';
        for (int s : ctx.slots) {
            if (c > 'I') break;
            map.put(c, s);
            c++;
        }

        char ch = p.charAt(ctx.patternIndex % p.length());
        ctx.patternIndex++;

        int slot = map.getOrDefault(ch, ctx.slots.get(0));

        ctx.push(slot);
        return slot;
    }
}