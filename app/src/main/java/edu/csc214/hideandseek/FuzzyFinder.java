package edu.csc214.hideandseek;

import java.util.List;
import java.util.Objects;

/**
 * Searches collections of {@link Feeling} objects for a golden fuzzy or cold
 * prickly.
 */
public class FuzzyFinder {
    private static final String GOLD = "gold";

    public int linearSearch(List<? extends Feeling> feelings) {
        Objects.requireNonNull(feelings, "Feelings cannot be null.");

        for (int i = 0; i < feelings.size(); i++) {
            if (GOLD.equals(feelings.get(i).description())) {
                return i;
            }
        }

        return -1;
    }

    public int binarySearch(List<? extends Feeling> feelings) {
        Objects.requireNonNull(feelings, "Feelings cannot be null.");

        int low = 0;
        int high = feelings.size() - 1;

        while (low <= high) {
            int middle = low + (high - low) / 2;
            int comparison = feelings.get(middle).description().compareTo(GOLD);

            if (comparison == 0) {
                return middle;
            }

            if (comparison < 0) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }

        return -1;
    }

    public int findPrickly(List<? extends Feeling> feelings) {
        Objects.requireNonNull(feelings, "Feelings cannot be null.");

        for (int i = 0; i < feelings.size(); i++) {
            if (feelings.get(i) instanceof Prickly) {
                return i;
            }
        }

        return -1;
    }
}
