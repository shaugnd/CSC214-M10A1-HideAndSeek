package edu.csc214.hideandseek;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FuzzyListGeneratorTest {
    // A few tests to ensure that I didn't mess up the list generator.
    @Test
    void zeroIterationsCreatesOnlyGoldFuzzyAndPrickly() {
        FuzzyListGenerator generator = new FuzzyListGenerator(0);

        ArrayList<Feeling> feelings = generator.sortedRainbowFuzzies();

        assertEquals(2, feelings.size());
        assertEquals(1, countDescriptions(feelings, "gold"));
        assertEquals(1, countPricklies(feelings));
    }

    @Test
    void oneIterationCreatesNineFeelings() {
        FuzzyListGenerator generator = new FuzzyListGenerator(1);

        ArrayList<Feeling> feelings = generator.sortedRainbowFuzzies();

        assertEquals(9, feelings.size());
    }

    @Test
    void manyIterationsCreateExpectedNumberOfFeelings() {
        FuzzyListGenerator generator = new FuzzyListGenerator(3);

        ArrayList<Feeling> feelings = generator.randomizedRainbowFuzzies();

        assertEquals(23, feelings.size());
        assertEquals(1, countDescriptions(feelings, "gold"));
        assertEquals(1, countPricklies(feelings));
    }

    @Test
    void interfaceSortedFeelingsAreInDescriptionOrder() {
        FuzzyListGenerator generator = new FuzzyListGenerator(2);

        ArrayList<Feeling> feelings = generator.sortedRainbowFuzzies();

        for (int i = 1; i < feelings.size(); i++) {
            assertTrue(feelings.get(i - 1).description().compareTo(feelings.get(i).description()) <= 0);
        }
    }

    @Test
    void interfaceGeneratedObjectsUseFeelingImplementations() {
        FuzzyListGenerator generator = new FuzzyListGenerator(0);

        ArrayList<Feeling> feelings = generator.sortedRainbowFuzzies();

        assertInstanceOf(Prickly.class, feelings.get(0));
        assertInstanceOf(Fuzzy.class, feelings.get(1));
    }

    private int countDescriptions(ArrayList<Feeling> feelings, String description) {
        return (int) feelings.stream()
            .filter(feeling -> feeling.description().equals(description))
            .count();
    }

    private int countPricklies(ArrayList<Feeling> feelings) {
        return (int) feelings.stream()
            .filter(Prickly.class::isInstance)
            .count();
    }
}
