package Week7;
import java.util.Stack;

/**
 * Sorts an array of integers using two Stack collections.
 */
public class NumberSorter {

    /**
     * Sorts the given numbers in ascending order.
     *
     * @param numbers the array of integers to sort
     */
    public void sort(int[] numbers) {
        sort(numbers, true);
    }

    /**
     * Sorts the given numbers using two stacks and prints the result.
     *
     * @param numbers   the array of integers to sort
     * @param ascending true to sort ascending, false to sort descending
     */
    public void sort(int[] numbers, boolean ascending) {
        // The source stack, from which the numbers are popped
        Stack<Integer> srcStack = new Stack<>();
        // The dest stack, to which the numbers are pushed
        Stack<Integer> destStack = new Stack<>();

        // Add the initial array of numbers to the source stack
        for (int number : numbers) {
            srcStack.push(number);
        }

        // Outer loop: continue until source stack is empty
        while (!srcStack.isEmpty()) {
            int next = srcStack.pop();

            // Inner loop: move out-of-order elements back to srcStack
            while (!destStack.isEmpty() && (ascending ? destStack.peek() > next : destStack.peek() < next)) {
                srcStack.push(destStack.pop());
            }

            // Place next in its sorted position on destStack
            destStack.push(next);
        }

        // Print all numbers on destStack
        System.out.println("Sorted (" + (ascending ? "ascending" : "descending") + "): " + destStack);
    }
}
