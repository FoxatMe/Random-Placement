package dev.foxatme.placement.util.inventory;

import dev.foxatme.placement.config.Config;
import net.minecraft.client.player.LocalPlayer;

public class CustomStrategy implements SlotStrategy {

    @Override
    public int select(LocalPlayer player, SlotContext ctx) {

        double[] weights = new double[9];
        double total = 0;

        for (int s : ctx.slots) {

            if (Config.customDisabled[s]) continue;

            double w = Config.customChances[s];

            if (Config.customRulesEnabled) {
                w *= rules(ctx, s);
            }

            if (Config.ruleHardLocks && Config.customLocked[s]) {
                w *= 12.0;
            }

            w *= diversity(ctx, s);
            w *= randomness();
            w *= repeat(ctx, s);
            w *= gap(ctx, s);
            w *= blacklist(ctx, s);
            w *= cluster(ctx, s);

            weights[s] = w;
            total += w;
        }

        int result = pick(ctx, weights, total);
        ctx.push(result);

        return result;
    }

    private double rules(SlotContext ctx, int slot) {

        double w = 1.0;

        if (Config.ruleNoSameTwice && slot == ctx.lastSlot) {
            w *= 0.2;
        }

        if (Config.ruleAvoidLastSlot && slot == ctx.lastSlot) {
            w *= 0.4;
        }

        if (Config.ruleWeightedHistory) {
            w *= history(ctx, slot);
        }

        if (Config.ruleAntiCluster) {
            w *= cluster(ctx, slot);
        }

        return w;
    }

    private double history(SlotContext ctx, int slot) {
        int c = ctx.slotCount[slot];
        return Math.max(0.2, 1.0 - c * 0.1);
    }

    private double diversity(SlotContext ctx, int slot) {

        if (Config.customDiversityBoost <= 0) return 1.0;

        int c = ctx.slotCount[slot];
        return 1.0 + Config.customDiversityBoost * 0.1 * (1.0 - c / 12.0);
    }

    private double randomness() {
        return 0.6 + (Config.customRandomness / 100.0);
    }

    private double repeat(SlotContext ctx, int slot) {
        if (slot == ctx.lastSlot && ctx.repeatCount >= Config.customMaxRepeat) {
            return 0.05;
        }
        return 1.0;
    }

    private double gap(SlotContext ctx, int slot) {

        if (Config.customMinGap <= 0) return 1.0;

        for (int i = 0; i < Config.customMinGap; i++) {
            int idx = (ctx.historyPtr - 1 - i + ctx.history.length) % ctx.history.length;
            if (ctx.history[idx] == slot) return 0.1;
        }

        return 1.0;
    }

    private double blacklist(SlotContext ctx, int slot) {

        int limit = Config.customRecentBlacklist;
        if (limit <= 0) return 1.0;

        for (int i = 0; i < limit; i++) {
            int idx = (ctx.historyPtr - 1 - i + ctx.history.length) % ctx.history.length;
            if (ctx.history[idx] == slot) return 0.05;
        }

        return 1.0;
    }

    private double cluster(SlotContext ctx, int slot) {
        int c = ctx.slotCount[slot];
        return Math.max(0.25, 1.0 - c * 0.15);
    }

    private int pick(SlotContext ctx, double[] w, double total) {

        if (total <= 0) {
            return ctx.slots.get(ctx.random.nextInt(ctx.slots.size()));
        }

        double r = ctx.random.nextDouble() * total;
        double c = 0;

        for (int s : ctx.slots) {
            c += w[s];
            if (r <= c) return s;
        }

        return ctx.slots.get(ctx.random.nextInt(ctx.slots.size()));
    }
}