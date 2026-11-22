package Week4;

public class Driver {

    /**
     * Main entry point for testing array length calculation and menu option validation.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        // --- Part 1: Test ArrayProcessor ---
        ArrayProcessor ap = new ArrayProcessor();
        int len = ap.getArrayLength(new String[] {"one", "two", "three"});
        System.out.println("Array length is " + len);

        System.out.println(); // Blank line for readable output

        // --- Part 2: Test Menu and InvalidOptionException ---
        Menu menu = new Menu();
        int[] testOptions = {1, 2, 3, 0, 5};

        // Loop through both valid and invalid options to verify exception handling
        for (int opt : testOptions) {
            try {
                menu.displayMenuOption(opt);
            } catch (InvalidOptionException e) {
                // Report the problem using the message stored in the exception
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
