package edu.csc214.hideandseek;

import java.util.Objects;

/**
 * Represents a fuzzy object identified by its color.
 */
public class Fuzzy implements Feeling {
    public final String color;

    public Fuzzy(String color) {
        this.color = Objects.requireNonNull(color, "Color cannot be null.");
    }

    @Override
    public String description() {
        return color;
    }
}
