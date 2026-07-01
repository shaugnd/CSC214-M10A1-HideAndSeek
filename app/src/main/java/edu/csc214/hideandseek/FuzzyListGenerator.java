package edu.csc214.hideandseek;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Generates sorted and randomized collections of rainbow fuzzies, one golden
 * fuzzy, and one cold prickly.
 */
public class FuzzyListGenerator {
    private static final String[] RAINBOW_COLORS = {
        "red", "orange", "yellow", "green", "blue", "indigo", "violet"
    };

    private final int iterations;

    public FuzzyListGenerator() {
        this(1000);
    }

    public FuzzyListGenerator(int iterations) {
        this.iterations = iterations;
    }

    public ArrayList<Feeling> randomizedRainbowFuzzies() {
        ArrayList<Feeling> feelings = createRainbowFeelings();
        Collections.shuffle(feelings);
        return feelings;
    }

    public ArrayList<Feeling> sortedRainbowFuzzies() {
        ArrayList<Feeling> feelings = createRainbowFeelings();
        feelings.sort(Comparator.comparing(Feeling::description));
        return feelings;
    }

    private ArrayList<Feeling> createRainbowFeelings() {
        ArrayList<Feeling> feelings = new ArrayList<>();

        for (int i = 0; i < iterations; i++) {
            for (String color : RAINBOW_COLORS) {
                feelings.add(new Fuzzy(color));
            }
        }

        feelings.add(new Fuzzy("gold"));
        feelings.add(new Prickly());
        return feelings;
    }
}
