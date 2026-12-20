package Week8;
/**
 * Driver class to test EmailStore and WordCounter.
 */
public class Driver {

    /**
     * Main entry point for testing lab8 classes.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        // --- Testing EmailStore ---
        System.out.println("=== EmailStore Test ===");
        EmailStore store = new EmailStore();

        System.out.println("Adding alice@example.com: " + store.addEmail("alice@example.com")); // true
        System.out.println("Adding bob@example.com: " + store.addEmail("bob@example.com"));     // true
        System.out.println("Adding alice@example.com again: " + store.addEmail("alice@example.com")); // false

        System.out.println("Has bob@example.com? " + store.hasEmail("bob@example.com"));         // true
        System.out.println("Has charlie@example.com? " + store.hasEmail("charlie@example.com")); // false

        System.out.println("\nStored emails:");
        store.displayEmails();

        // --- Testing WordCounter ---
        System.out.println("\n=== WordCounter Test ===");
        WordCounter wc = new WordCounter();
        wc.addSentence("This sentence has the word has in it twice");
        wc.outputResults();
    }
}