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
}
