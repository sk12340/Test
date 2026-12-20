package Week7;
/**
 * Driver class to test NameManager and NumberSorter.
 */
public class Driver {

    /**
     * Main entry point for testing lab7 classes.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        // --- Testing NameManager ---
        System.out.println("=== NameManager Test ===");
        NameManager manager = new NameManager();
        manager.addName("M.Mickleson");
        manager.addName("Johnua Taylor Biggs");
        manager.addName("P.Smith");
        manager.addName("Peter Jonathan Smythton");
        manager.addName("P.Thompson");

        System.out.println("All names:");
        manager.printNames();

        manager.removeLongNames();
        System.out.println("\nAfter removing names > 15 characters:");
        manager.printNames();

        // --- Testing NumberSorter ---
        System.out.println("\n=== NumberSorter Test ===");
        NumberSorter sorter = new NumberSorter();

        sorter.sort(new int[]{1, 9, 2, 3, 10, 8, 12, 1, 99, 2, 43, 68, 109, 0});
        sorter.sort(new int[]{1, 2, 3, 4});
        sorter.sort(new int[]{4, 3, 2, 1});

        System.out.println("\nDescending tests:");
        sorter.sort(new int[]{1, 9, 2, 3, 10, 8, 12, 1, 99, 2, 43, 68, 109, 0}, false);
        sorter.sort(new int[]{1, 2, 3, 4}, false);
    }
}
