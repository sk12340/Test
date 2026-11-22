package Week3;

import java.util.Random;

/**
 * Driver class to test the functionality of the Stats class using randomly generated numbers.
 */
public class Driver {

    /**
     * Main entry point of the application. Populates a Stats object with random
     * numbers and displays its statistical summary to the console.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        final int VALUES = 10;

        // Initialize the Stats container and random number generator
        Stats stats = new Stats(VALUES);
        Random random = new Random();

        // Populate the Stats object with random integers between 0 and 99
        for (int i = 0; i < VALUES; i++) {
            stats.addValue(random.nextInt(100));
        }

        // Print the stored array and calculated statistics to the console
        System.out.println("Numbers stored : ");
        System.out.println(stats);
        System.out.println("Average = " + stats.getAverage());
        System.out.println("Count = " + stats.getCount());
        System.out.println("Total = " + stats.getTotal());
        System.out.println("Minimum value = " + stats.getMin());
        System.out.println("Maximum value = " + stats.getMax());
    }
}
