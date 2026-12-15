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
}
