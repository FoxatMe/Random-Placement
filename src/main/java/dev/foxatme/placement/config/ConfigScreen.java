package dev.foxatme.placement.config;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ConfigScreen {

    public static Screen build(Screen parent) {

        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.translatable("randomplacement.title"));

        ConfigEntryBuilder entry = builder.entryBuilder();

        var general = builder.getOrCreateCategory(
                Component.translatable("randomplacement.category.general")
        );

        general.addEntry(
                entry.startEnumSelector(
                                Component.translatable("randomplacement.option.mode"),
                                OverlayConfig.Mode.class,
                                Config.placementMode
                        )
                        .setDefaultValue(Config.DEFAULT_PLACEMENT_MODE)
                        .setTooltip(Component.translatable("randomplacement.tooltip.mode"))
                        .setSaveConsumer(v -> Config.placementMode = v)
                        .build()
        );

        general.addEntry(
                entry.startEnumSelector(
                                Component.translatable("randomplacement.option.position"),
                                OverlayConfig.Position.class,
                                Config.overlayPosition
                        )
                        .setDefaultValue(Config.DEFAULT_OVERLAY_POSITION)
                        .setTooltip(Component.translatable("randomplacement.tooltip.position"))
                        .setSaveConsumer(v -> Config.overlayPosition = v)
                        .build()
        );

        general.addEntry(
                entry.startEnumSelector(
                                Component.translatable("randomplacement.option.icon"),
                                OverlayConfig.Icon.class,
                                Config.overlayIcon
                        )
                        .setDefaultValue(Config.DEFAULT_OVERLAY_ICON)
                        .setTooltip(Component.translatable("randomplacement.tooltip.icon"))
                        .setSaveConsumer(v -> Config.overlayIcon = v)
                        .build()
        );

        var custom = builder.getOrCreateCategory(
                Component.translatable("randomplacement.category.custom")
        );

        custom.addEntry(
                entry.startIntSlider(
                                Component.translatable("randomplacement.custom.randomness"),
                                Config.customRandomness,
                                0,
                                100
                        )
                        .setDefaultValue(Config.DEFAULT_CUSTOM_RANDOMNESS)
                        .setTooltip(Component.translatable("randomplacement.tooltip.randomness"))
                        .setSaveConsumer(v -> Config.customRandomness = v)
                        .build()
        );

        custom.addEntry(
                entry.startIntSlider(
                                Component.translatable("randomplacement.custom.max_repeat"),
                                Config.customMaxRepeat,
                                1,
                                10
                        )
                        .setDefaultValue(Config.DEFAULT_CUSTOM_MAX_REPEAT)
                        .setTooltip(Component.translatable("randomplacement.tooltip.max_repeat"))
                        .setSaveConsumer(v -> Config.customMaxRepeat = v)
                        .build()
        );

        custom.addEntry(
                entry.startIntSlider(
                                Component.translatable("randomplacement.custom.min_gap"),
                                Config.customMinGap,
                                0,
                                20
                        )
                        .setDefaultValue(Config.DEFAULT_CUSTOM_MIN_GAP)
                        .setTooltip(Component.translatable("randomplacement.tooltip.min_gap"))
                        .setSaveConsumer(v -> Config.customMinGap = v)
                        .build()
        );

        custom.addEntry(
                entry.startIntSlider(
                                Component.translatable("randomplacement.custom.blacklist"),
                                Config.customRecentBlacklist,
                                0,
                                10
                        )
                        .setDefaultValue(Config.DEFAULT_CUSTOM_RECENT_BLACKLIST)
                        .setTooltip(Component.translatable("randomplacement.tooltip.blacklist"))
                        .setSaveConsumer(v -> Config.customRecentBlacklist = v)
                        .build()
        );

        custom.addEntry(
                entry.startIntSlider(
                                Component.translatable("randomplacement.custom.diversity"),
                                Config.customDiversityBoost,
                                0,
                                10
                        )
                        .setDefaultValue(Config.DEFAULT_CUSTOM_DIVERSITY_BOOST)
                        .setTooltip(Component.translatable("randomplacement.tooltip.diversity"))
                        .setSaveConsumer(v -> Config.customDiversityBoost = v)
                        .build()
        );

        var slots = entry.startSubCategory(
                Component.translatable("randomplacement.custom.slots")
        );

        for (int i = 0; i < 9; i++) {

            final int index = i;

            slots.add(
                    entry.startIntSlider(
                                    Component.translatable("randomplacement.slot." + i),
                                    Config.customChances[i],
                                    0,
                                    100
                            )
                            .setDefaultValue(Config.DEFAULT_CUSTOM_CHANCES[i])
                            .setTooltip(Component.translatable("randomplacement.tooltip.slot"))
                            .setSaveConsumer(v -> Config.customChances[index] = v)
                            .build()
            );
        }

        custom.addEntry(slots.build());

        var rules = entry.startSubCategory(
                Component.translatable("randomplacement.category.rules")
        );

        rules.add(
                entry.startBooleanToggle(
                                Component.translatable("randomplacement.rules.enable"),
                                Config.customRulesEnabled
                        )
                        .setDefaultValue(Config.DEFAULT_CUSTOM_RULES_ENABLED)
                        .setTooltip(Component.translatable("randomplacement.tooltip.rules_enable"))
                        .setSaveConsumer(v -> Config.customRulesEnabled = v)
                        .build()
        );

        rules.add(
                entry.startBooleanToggle(
                                Component.translatable("randomplacement.rule.no_same_twice"),
                                Config.ruleNoSameTwice
                        )
                        .setDefaultValue(Config.DEFAULT_RULE_NO_SAME_TWICE)
                        .setTooltip(Component.translatable("randomplacement.tooltip.no_same_twice"))
                        .setSaveConsumer(v -> Config.ruleNoSameTwice = v)
                        .build()
        );

        rules.add(
                entry.startBooleanToggle(
                                Component.translatable("randomplacement.rule.avoid_last"),
                                Config.ruleAvoidLastSlot
                        )
                        .setDefaultValue(Config.DEFAULT_RULE_AVOID_LAST_SLOT)
                        .setTooltip(Component.translatable("randomplacement.tooltip.avoid_last"))
                        .setSaveConsumer(v -> Config.ruleAvoidLastSlot = v)
                        .build()
        );

        rules.add(
                entry.startBooleanToggle(
                                Component.translatable("randomplacement.rule.anti_cluster"),
                                Config.ruleAntiCluster
                        )
                        .setDefaultValue(Config.DEFAULT_RULE_ANTI_CLUSTER)
                        .setTooltip(Component.translatable("randomplacement.tooltip.anti_cluster"))
                        .setSaveConsumer(v -> Config.ruleAntiCluster = v)
                        .build()
        );

        rules.add(
                entry.startBooleanToggle(
                                Component.translatable("randomplacement.rule.weighted_history"),
                                Config.ruleWeightedHistory
                        )
                        .setDefaultValue(Config.DEFAULT_RULE_WEIGHTED_HISTORY)
                        .setTooltip(Component.translatable("randomplacement.tooltip.weighted_history"))
                        .setSaveConsumer(v -> Config.ruleWeightedHistory = v)
                        .build()
        );

        rules.add(
                entry.startBooleanToggle(
                                Component.translatable("randomplacement.rule.hard_locks"),
                                Config.ruleHardLocks
                        )
                        .setDefaultValue(Config.DEFAULT_RULE_HARD_LOCKS)
                        .setTooltip(Component.translatable("randomplacement.tooltip.hard_locks"))
                        .setSaveConsumer(v -> Config.ruleHardLocks = v)
                        .build()
        );

        custom.addEntry(rules.build());

        var pattern = builder.getOrCreateCategory(
                Component.translatable("randomplacement.category.pattern")
        );

        pattern.addEntry(
                entry.startStrField(
                                Component.translatable("randomplacement.pattern"),
                                Config.patternString
                        )
                        .setDefaultValue(Config.DEFAULT_PATTERN)
                        .setTooltip(Component.translatable("randomplacement.tooltip.pattern"))
                        .setSaveConsumer(v -> Config.patternString = v)
                        .build()
        );

        builder.setSavingRunnable(Config::save);

        return builder.build();
    }
}