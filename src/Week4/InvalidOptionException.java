/**
 * Custom checked exception thrown when a user selects an out-of-range menu option.
 */
package Week4;

public class InvalidOptionException extends Exception {

    /**
     * Constructs a new InvalidOptionException with no detail message.
     */
    public InvalidOptionException() {
        super();
    }

    /**
     * Constructs a new InvalidOptionException with the specified detail message.
     *
     * @param message the detail message explaining why the option is invalid
     */
    public InvalidOptionException(String message) {
        super(message);
    }
}
