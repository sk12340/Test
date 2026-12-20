package Week8;
import java.util.HashMap;
import java.util.Map;

/**
 * Counts occurrences of unique words within sentences using a HashMap.
 */
public class WordCounter {

    /** Maps words to their occurrence count. */
    private final Map<String, Integer> wordMap = new HashMap<>();

    /**
     * Adds a single word to the map, inserting 1 if new or incrementing its count.
     *
     * @param word the word to record
     */
    public void addWord(String word) {
        String key = word.toLowerCase();
        if (wordMap.containsKey(key)) {
            wordMap.put(key, wordMap.get(key) + 1);
        } else {
            wordMap.put(key, 1);
        }
    }

    /**
     * Splits a space-separated sentence into words and records each word.
     *
     * @param sentence the sentence to process
     */
    public void addSentence(String sentence) {
        String[] words = sentence.split(" ");
        for (String word : words) {
            if (!word.isEmpty()) {
                addWord(word);
            }
        }
    }

    /**
     * Displays each word in the map along with its occurrence count.
     */
    public void outputResults() {
        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}