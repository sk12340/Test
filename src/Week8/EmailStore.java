package Week8;
import java.util.HashSet;
import java.util.Set;

/**
 * Stores a collection of unique email addresses using a HashSet.
 */
public class EmailStore {

    /** Set storing unique email addresses. */
    private Set<String> emailAddresses = new HashSet<>();

    /**
     * Adds an email address to the store if it is not already present.
     *
     * @param email the email address to add
     * @return true if added, false if it was a duplicate
     */
    public boolean addEmail(String email) {
        return emailAddresses.add(email);
    }

    /**
     * Checks whether the given email address is already stored.
     *
     * @param email the email address to check
     * @return true if the email exists in the store, false otherwise
     */
    public boolean hasEmail(String email) {
        return emailAddresses.contains(email);
    }

    /**
     * Iterates over the set and displays each stored email address.
     */
    public void displayEmails() {
        for (String email : emailAddresses) {
            System.out.println(email);
        }
    }
}
