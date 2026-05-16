package dev.foxatme.placement.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public final class Config {

    public static final boolean DEFAULT_ENABLED = true;
    public static final boolean DEFAULT_RANDOM_MODE_ENABLED = false;

    public static final OverlayConfig.Position DEFAULT_OVERLAY_POSITION =
            OverlayConfig.Position.RIGHT;

    public static final OverlayConfig.Icon DEFAULT_OVERLAY_ICON =
            OverlayConfig.Icon.BLOCK;

    public static final OverlayConfig.Mode DEFAULT_PLACEMENT_MODE =
            OverlayConfig.Mode.RANDOM;

    public static final int[] DEFAULT_CUSTOM_CHANCES =
            new int[]{100, 100, 100, 100, 100, 100, 100, 100, 100};

    public static final boolean DEFAULT_CUSTOM_RULES_ENABLED = false;

    public static final int DEFAULT_CUSTOM_RANDOMNESS = 100;
    public static final int DEFAULT_CUSTOM_MAX_REPEAT = 3;
    public static final int DEFAULT_CUSTOM_MIN_GAP = 0;
    public static final int DEFAULT_CUSTOM_RECENT_BLACKLIST = 0;
    public static final int DEFAULT_CUSTOM_DIVERSITY_BOOST = 0;

    public static final boolean DEFAULT_RULE_NO_SAME_TWICE = false;
    public static final boolean DEFAULT_RULE_AVOID_LAST_SLOT = false;
    public static final boolean DEFAULT_RULE_ANTI_CLUSTER = false;
    public static final boolean DEFAULT_RULE_WEIGHTED_HISTORY = true;
    public static final boolean DEFAULT_RULE_HARD_LOCKS = true;

    public static final boolean[] DEFAULT_CUSTOM_LOCKED =
            new boolean[9];

    public static final boolean[] DEFAULT_CUSTOM_DISABLED =
            new boolean[9];

    public static final String DEFAULT_PATTERN =
            "AABABBACACCCBBACCC";

    public static boolean enabled = DEFAULT_ENABLED;
    public static boolean randomModeEnabled = DEFAULT_RANDOM_MODE_ENABLED;

    public static OverlayConfig.Position overlayPosition =
            DEFAULT_OVERLAY_POSITION;

    public static OverlayConfig.Icon overlayIcon =
            DEFAULT_OVERLAY_ICON;

    public static OverlayConfig.Mode placementMode =
            DEFAULT_PLACEMENT_MODE;

    public static int[] customChances =
            DEFAULT_CUSTOM_CHANCES.clone();

    public static boolean customRulesEnabled =
            DEFAULT_CUSTOM_RULES_ENABLED;

    public static int customRandomness =
            DEFAULT_CUSTOM_RANDOMNESS;

    public static int customMaxRepeat =
            DEFAULT_CUSTOM_MAX_REPEAT;

    public static int customMinGap =
            DEFAULT_CUSTOM_MIN_GAP;

    public static int customRecentBlacklist =
            DEFAULT_CUSTOM_RECENT_BLACKLIST;

    public static int customDiversityBoost =
            DEFAULT_CUSTOM_DIVERSITY_BOOST;

    public static boolean ruleNoSameTwice =
            DEFAULT_RULE_NO_SAME_TWICE;

    public static boolean ruleAvoidLastSlot =
            DEFAULT_RULE_AVOID_LAST_SLOT;

    public static boolean ruleAntiCluster =
            DEFAULT_RULE_ANTI_CLUSTER;

    public static boolean ruleWeightedHistory =
            DEFAULT_RULE_WEIGHTED_HISTORY;

    public static boolean ruleHardLocks =
            DEFAULT_RULE_HARD_LOCKS;

    public static boolean[] customLocked =
            DEFAULT_CUSTOM_LOCKED.clone();

    public static boolean[] customDisabled =
            DEFAULT_CUSTOM_DISABLED.clone();

    public static String patternString =
            DEFAULT_PATTERN;

    private static final File FILE =
            new File("config/random-placement.json");

    private static final Gson GSON =
            new GsonBuilder().setPrettyPrinting().create();

    private Config() {}

    public static void load() {

        try {

            if (!FILE.exists()) {
                save();
                return;
            }

            FileReader reader = new FileReader(FILE);

            Data d = GSON.fromJson(reader, Data.class);

            reader.close();

            if (d != null) {

                enabled = d.enabled;
                randomModeEnabled = d.randomModeEnabled;

                overlayPosition =
                        d.overlayPosition != null
                                ? d.overlayPosition
                                : DEFAULT_OVERLAY_POSITION;

                overlayIcon =
                        d.overlayIcon != null
                                ? d.overlayIcon
                                : DEFAULT_OVERLAY_ICON;

                placementMode =
                        d.placementMode != null
                                ? d.placementMode
                                : DEFAULT_PLACEMENT_MODE;

                customChances =
                        d.customChances != null
                                ? d.customChances
                                : DEFAULT_CUSTOM_CHANCES.clone();

                customRulesEnabled = d.customRulesEnabled;

                customRandomness = d.customRandomness;
                customMaxRepeat = d.customMaxRepeat;
                customMinGap = d.customMinGap;
                customRecentBlacklist = d.customRecentBlacklist;
                customDiversityBoost = d.customDiversityBoost;

                ruleNoSameTwice = d.ruleNoSameTwice;
                ruleAvoidLastSlot = d.ruleAvoidLastSlot;
                ruleAntiCluster = d.ruleAntiCluster;
                ruleWeightedHistory = d.ruleWeightedHistory;
                ruleHardLocks = d.ruleHardLocks;

                customLocked =
                        d.customLocked != null
                                ? d.customLocked
                                : DEFAULT_CUSTOM_LOCKED.clone();

                customDisabled =
                        d.customDisabled != null
                                ? d.customDisabled
                                : DEFAULT_CUSTOM_DISABLED.clone();

                patternString =
                        d.patternString != null
                                ? d.patternString
                                : DEFAULT_PATTERN;
            }

            if (patternString == null || patternString.isEmpty()) {
                patternString = DEFAULT_PATTERN;
            }

        } catch (Exception ignored) {}
    }

    public static void save() {

        try {

            Data d = new Data();

            d.enabled = enabled;
            d.randomModeEnabled = randomModeEnabled;

            d.overlayPosition = overlayPosition;
            d.overlayIcon = overlayIcon;

            d.placementMode = placementMode;

            d.customChances = customChances;

            d.customRulesEnabled = customRulesEnabled;

            d.customRandomness = customRandomness;
            d.customMaxRepeat = customMaxRepeat;
            d.customMinGap = customMinGap;
            d.customRecentBlacklist = customRecentBlacklist;
            d.customDiversityBoost = customDiversityBoost;

            d.ruleNoSameTwice = ruleNoSameTwice;
            d.ruleAvoidLastSlot = ruleAvoidLastSlot;
            d.ruleAntiCluster = ruleAntiCluster;
            d.ruleWeightedHistory = ruleWeightedHistory;
            d.ruleHardLocks = ruleHardLocks;

            d.customLocked = customLocked;
            d.customDisabled = customDisabled;

            d.patternString = patternString;

            FILE.getParentFile().mkdirs();

            FileWriter writer = new FileWriter(FILE);

            GSON.toJson(d, writer);

            writer.close();

        } catch (Exception ignored) {}
    }

    private static class Data {

        boolean enabled;
        boolean randomModeEnabled;

        OverlayConfig.Position overlayPosition;
        OverlayConfig.Icon overlayIcon;
        OverlayConfig.Mode placementMode;

        int[] customChances;

        boolean customRulesEnabled;

        int customRandomness;
        int customMaxRepeat;
        int customMinGap;
        int customRecentBlacklist;
        int customDiversityBoost;

        boolean ruleNoSameTwice;
        boolean ruleAvoidLastSlot;
        boolean ruleAntiCluster;
        boolean ruleWeightedHistory;
        boolean ruleHardLocks;

        boolean[] customLocked;
        boolean[] customDisabled;

        String patternString;
    }
}