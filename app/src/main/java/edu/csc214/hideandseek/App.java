package edu.csc214.hideandseek;

import java.util.List;
import java.util.function.ToIntFunction;

/**
 * Runs the required linear-search, binary-search, and cold-prickly trials.
 *
 * <p>Each search reports its returned index, whether that index identifies the
 * intended object, and the elapsed search time in nanoseconds.</p>
 */
public class App {
    // This one is pretty straight forward without a lot of UI elements or really
    // any user interaction, so I'll just keep driver components in App.  No need
    // to overengineer this.
    
    public static void main(String[] args) {
        FuzzyListGenerator generator = new FuzzyListGenerator();
        FuzzyFinder finder = new FuzzyFinder();

        List<Feeling> sortedFeelings = generator.sortedRainbowFuzzies();
        List<Feeling> randomizedFeelings = generator.randomizedRainbowFuzzies();

        System.out.println("Hide and Seek Search Results");
        System.out.println();

        runGoldenTrial("Linear search, sorted list", sortedFeelings, finder::linearSearch);
        runGoldenTrial("Linear search, randomized list", randomizedFeelings, finder::linearSearch);
        runGoldenTrial("Binary search, sorted list", sortedFeelings, finder::binarySearch);
        runGoldenTrial("Binary search, randomized list", randomizedFeelings, finder::binarySearch);
        runPricklyTrial("Cold prickly, randomized list", randomizedFeelings, finder::findPrickly);

        System.out.println();
        System.out.println("Binary search requires sorted input.");
        System.out.println("Its randomized-list result is unreliable, even when it succeeds by chance.");
    }

    private static void runGoldenTrial(String label, List<Feeling> feelings, ToIntFunction<List<Feeling>> search) {
        long startTime = System.nanoTime();
        int index = search.applyAsInt(feelings);
        long elapsedTime = System.nanoTime() - startTime;
        boolean valid = index >= 0 && index < feelings.size() && feelings.get(index) instanceof Fuzzy
            && "gold".equals(feelings.get(index).description());

        printResult(label, index, valid, elapsedTime);
    }

    private static void runPricklyTrial(String label, List<Feeling> feelings, ToIntFunction<List<Feeling>> search) {
        long startTime = System.nanoTime();
        int index = search.applyAsInt(feelings);
        long elapsedTime = System.nanoTime() - startTime;
        boolean valid = index >= 0 && index < feelings.size() && feelings.get(index) instanceof Prickly;

        printResult(label, index, valid, elapsedTime);
    }

    private static void printResult(String label, int index, boolean valid, long elapsedTime) {
        System.out.printf("%-36s index: %-5d valid: %-5s time: %,d ns%n", label, index, valid, elapsedTime);
    }
}
