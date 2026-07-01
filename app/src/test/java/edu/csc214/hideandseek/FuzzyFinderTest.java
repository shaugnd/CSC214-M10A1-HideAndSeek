package edu.csc214.hideandseek;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FuzzyFinderTest {
    // ZOMBIE organized tests across linear search, binary search and prickly search.
    private final FuzzyFinder finder = new FuzzyFinder();

    @Test
    void zeroEmptyListReturnsNegativeOne() {
        List<Feeling> feelings = List.of();

        assertEquals(-1, finder.linearSearch(feelings));
        assertEquals(-1, finder.binarySearch(feelings));
        assertEquals(-1, finder.findPrickly(feelings));
    }

    @Test
    void oneGoldenFuzzyIsFoundAtIndexZero() {
        List<Feeling> feelings = List.of(new Fuzzy("gold"));

        assertEquals(0, finder.linearSearch(feelings));
        assertEquals(0, finder.binarySearch(feelings));
    }

    @Test
    void manyLinearSearchFindsGoldenFuzzy() {
        List<Feeling> feelings = List.of(
            new Fuzzy("red"),
            new Prickly(),
            new Fuzzy("blue"),
            new Fuzzy("gold"),
            new Fuzzy("violet")
        );

        assertEquals(3, finder.linearSearch(feelings));
    }

    @Test
    void manyBinarySearchFindsGoldenFuzzyInSortedList() {
        List<Feeling> feelings = List.of(
            new Prickly(),
            new Fuzzy("blue"),
            new Fuzzy("gold"),
            new Fuzzy("green"),
            new Fuzzy("red"),
            new Fuzzy("violet")
        );

        assertEquals(2, finder.binarySearch(feelings));
    }

    @Test
    void boundaryLinearSearchFindsFirstAndLastPositions() {
        List<Feeling> first = List.of(new Fuzzy("gold"), new Fuzzy("red"));
        List<Feeling> last = List.of(new Fuzzy("red"), new Fuzzy("gold"));

        assertEquals(0, finder.linearSearch(first));
        assertEquals(1, finder.linearSearch(last));
    }

    @Test
    void boundaryBinarySearchFindsFirstAndLastPositions() {
        List<Feeling> first = List.of(new Fuzzy("gold"), new Fuzzy("red"));
        List<Feeling> last = List.of(new Fuzzy("blue"), new Fuzzy("gold"));

        assertEquals(0, finder.binarySearch(first));
        assertEquals(1, finder.binarySearch(last));
    }

    @Test
    void interfacePricklyIsFoundAmongFeelingObjects() {
        List<Feeling> feelings = List.of(
            new Fuzzy("red"),
            new Fuzzy("gold"),
            new Prickly()
        );

        assertEquals(2, finder.findPrickly(feelings));
    }

    @Test
    void exceptionNullListIsRejected() {
        assertThrows(NullPointerException.class, () -> finder.linearSearch(null));
        assertThrows(NullPointerException.class, () -> finder.binarySearch(null));
        assertThrows(NullPointerException.class, () -> finder.findPrickly(null));
    }
}
