package dev.foxatme.placement.config;

public class OverlayConfig {

    public enum Position {
        LEFT,
        RIGHT,
        TOP,
        BOTTOM
    }

    public enum Icon {
        BLOCK,
        FOX,
        FOX_MONO
    }

    public enum Mode {
        RANDOM,
        SMART,
        CUSTOM,
        PATTERN
    }
}