package Week7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Manages a list of names and supports adding, printing,
 * and removing names longer than 15 characters.
 */
public class NameManager {

    /** List storing all added names. */
    private List<String> names = new ArrayList<>();

    /**
     * Adds a name to the list.
     *
     * @param name the name to add
     */
    public void addName(String name) {
        names.add(name);
    }

    /**
     * Prints every name currently stored in the list to the console.
     */
    public void printNames() {
        for (String name : names) {
            System.out.println(name);
        }
    }

    /**
     * Removes any name from the list that is strictly longer than 15 characters
     * using an explicit Iterator.
     */
    public void removeLongNames() {
        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) {
            String current = iterator.next();
            if (current.length() > 15) {
                iterator.remove();
            }
        }
    }
}
