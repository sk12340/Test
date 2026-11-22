package Week3;
import java.util.Arrays;

/**
 * Stores a collection of integer values and provides statistical calculations
 * such as minimum, maximum, total, and average.
 */
public class Stats {

    /** Array storing the integer values. */
    private int[] numbers;

    /** Tracks the current number of values added to the array. */
    private int count;

    /**
     * Constructs a new Stats object with a specified storage capacity.
     *
     * @param capacity the maximum number of integer values that can be stored
     */
    public Stats(int capacity) {
        numbers = new int[capacity];
        count = 0;
    }

    /**
     * Adds a new integer value to the array and increments the element count.
     *
     * @param value the integer value to be added
     */
    public void addValue(int value) {
        // Store the value at the next available index and increment count
        numbers[count] = value;
        count++;
    }

    /**
     * Returns the total capacity (length) of the numbers array.
     *
     * @return the length of the numbers array
     */
    public int getCount() {
        return numbers.length;
    }

    /**
     * Finds and returns the highest integer value stored in the array.
     *
     * @return the maximum value in the array
     */
    public int getMax() {
        // Assume the first element is the maximum initially
        int max = numbers[0];

        // Iterate through the remaining elements to find a larger value
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        return max;
    }

    /**
     * Finds and returns the lowest integer value stored in the array.
     *
     * @return the minimum value in the array
     */
    public int getMin() {
        // Assume the first element is the minimum initially
        int min = numbers[0];

        // Iterate through the remaining elements to find a smaller value
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }
        return min;
    }

    /**
     * Calculates and returns the sum of all values in the array.
     *
     * @return the total sum of the stored integers
     */
    public int getTotal() {
        int total = 0;

        // Accumulate the sum of all elements in the array
        for (int i = 0; i < numbers.length; i++) {
            total += numbers[i];
        }
        return total;
    }

    /**
     * Calculates and returns the arithmetic mean (average) of the stored values.
     *
     * @return the average of all values as a double
     */
    public double getAverage() {
        int total = 0;

        // Sum all elements before dividing by the array length
        for (int i = 0; i < numbers.length; i++) {
            total += numbers[i];
        }

        // Cast to double to ensure floating-point division
        double average = total / (double) numbers.length;
        return average;
    }

    /**
     * Returns a string representation of the stored integer array.
     *
     * @return a formatted string listing all numbers in the array
     */
    @Override
    public String toString() {
        return Arrays.toString(numbers);
    }
}

