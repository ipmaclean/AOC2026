package org.aoc2026.day02;

public enum Colour {
    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v');

    private final char label;

    Colour(char label) {
        this.label = label;
    }

    public static Colour valueOfLabel(char label) {
        for (Colour colour : values()) {
            if (java.util.Objects.equals(colour.label, label)) {
                return colour;
            }
        }
        throw new IllegalArgumentException("Not a valid Colour label");
    }
}
