import org.w3c.dom.Node;

import java.util.ArrayList;

/**
 * Generates and displays reports for the Text File Analyzer.
 * Displays statistics, frequency rankings, alphabetical
 * word lists, and individual word search results.
 */
public class ReportGenerator {
    /**
     * Displays the total and unique word counts.
     *
     * @param analyzer the text analyzer containing the results
     */
    public void displayStatistics(TextAnalyzer analyzer) {
        System.out.println("\n========== WORD STATISTICS ==========");
        System.out.println("Total words: "
                + analyzer.getTotalWordCount());
        System.out.println("Unique words: "
                + analyzer.getUniqueWordCount());
        System.out.println("=====================================");
    }

    /**
     * Displays all words ranked by how often they appear.
     * Gets the list of words sorted by frequency and prints each
     * word along with its rank and number of occurrences.
     *
     * @param analyzer the text analyzer containing the results
     */

    public void displayFrequencyRanking(TextAnalyzer analyzer) {
        System.out.println("\n========== FREQUENCY RANKING ==========");
        // Get the list of words sorted by frequency.
        ArrayList<Node> words = analyzer.getWordsByFrequency();
        // column headings
        System.out.printf("%-8s %-25s %s%n",
                "Rank", "Word", "Frequency");
        // Start the ranking at 1.
        int rank = 1;
        // Loop through each word and display its rank and frequency.
        for (Node node : words) {
            System.out.printf("%-8d %-25s %d%n",
                    rank, node.getWord(), node.getFrequency());
            // Move to the next ranking position.
            rank++;
        }
        System.out.println("=======================================");
    }

    /**
     * Displays all unique words in alphabetical order.
     * Gets the alphabetically sorted word list from the
     * TextAnalyzer and prints each word with its frequency.
     *
     * @param analyzer the text analyzer containing the results
     */
    public void displayAlphabeticalWords(TextAnalyzer analyzer) {

        System.out.println("\n========== ALPHABETICAL LIST ==========");
        // Get the list of words in alphabetical order.
        ArrayList<Node> words = analyzer.getWordsAlphabetically();

        // Display the column headings.
        System.out.printf("%-25s %s%n", "Word", "Frequency");

        // Loop through the list and display each word and its frequency.
        for (Node node : words) {
            System.out.printf("%-25s %d%n",
                    node.getWord(), node.getFrequency());
        }
        System.out.println("=======================================");
    }

    /**
     * Searches for a specific word and displays its results.
     * Gets the word's frequency from the TextAnalyzer.
     * If the word does not exist, it displays a not found message.
     *
     * @param analyzer the text analyzer containing the results
     * @param word     the word to search for
     */
    public void displaySearchResult(TextAnalyzer analyzer, String word) {

        // Get the frequency of the word from the TextAnalyzer.
        int frequency = analyzer.searchWord(word);

        System.out.println("\n========== SEARCH RESULTS ==========");

        // Check if word exists in the text file.
        if (frequency == 0) {
            System.out.println("Word not found: " + word);
        } else {
            // Display the word and its frequency.
            System.out.println("Word: " + word);
            System.out.println("Frequency: " + frequency);
        }

        System.out.println("====================================");
    }
}

