/**
 * Represents a simple console menu that validates and displays selected options.
 */
package Week4;

public class Menu {

    /**
     * Displays the chosen menu option if it falls within the valid range (1 to 3).
     *
     * @param opt the menu option number selected
     * @throws InvalidOptionException if the option is less than 1 or greater than 3
     */
    public void displayMenuOption(int opt) throws InvalidOptionException {
        // Validate that the selected option is within the accepted 1-3 range
        if (opt >= 1 && opt <= 3) {
            System.out.println("Menu option " + opt + " selected");
        } else {
            throw new InvalidOptionException("Invalid option: " + opt + ". Please select an option between 1 and 3.");
        }
    }
}
