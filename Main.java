
import java.util.Scanner;
import java.io.IOException;
import java.nio.file.InvalidPathException;

/**
 * Controls the Java Text File Analyzer application.
 * Handles user input, file processing, and menu navigation.
 */
public class Main {

    /**
     * Description: Starts the Java Text File Analyzer application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        // Read user input
        Scanner scanner = new Scanner(System.in);

        // Create application objects
        FileProcessor processor = new FileProcessor();
        TextAnalyzer analyzer = new TextAnalyzer();

        // Program title
        System.out.println("==============================");
        System.out.println("    JAVA TEXT FILE ANALYZER");
        System.out.println("==============================");

        // Run prompt until a valid file is entered 
        while (true) {
            
            // Asking for file path 
            System.out.print("\nEnter the text file path: ");
            String filePath = scanner.nextLine().trim();

            try {

                // Read and normalize file contents
                String[] words = processor.processFile(filePath);
                
                // Check if file contains words
                if (words.length == 0) {
                    System.out.println("Error: The file has no words.");
                    continue;
                }

                analyzer.analyze(words);
                System.out.println("File processed successfully!");
                break;

            } catch (IOException | InvalidPathException e) {
                System.out.println("Error: Unable to read the file.");
                System.out.println("Please enter a valid file path.");
            }
        }

        boolean running = true;

        while (running) {
            displayMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    System.out.println("Total words: "
                            + analyzer.getTotalWordCount());
                    System.out.println("Unique words: "
                            + analyzer.getUniqueWordCount());
                    break;

                case "2":
                    System.out.println("\nWord Frequency Ranking:");

                    for (Node node : analyzer.getWordsByFrequency()) {
                        System.out.println(node.getWord() + ": "
                                + node.getFrequency());
                    }
                    break;

                case "3":
                    System.out.println("\nAlphabetical Word List:");

                    for (Node node : analyzer.getWordsAlphabetically()) {
                        System.out.println(node.getWord() + ": "
                                + node.getFrequency());
                    }
                    break;

                case "4":
                    System.out.print("Enter a word to search: ");
                    String word = scanner.nextLine().trim();

                    int frequency = analyzer.searchWord(word);

                    if (frequency == 0) {
                        System.out.println("Word not found.");
                    } else {
                        System.out.println(word + " appears "
                                + frequency + " time(s).");
                    }
                    break;

                case "5":
                    running = false;
                    System.out.println("Thank you for using the analyzer!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    /**
     * Displays the available menu options.
     */
    private static void displayMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Display word statistics");
        System.out.println("2. Display word frequency ranking");
        System.out.println("3. Display words alphabetically");
        System.out.println("4. Search for a word");
        System.out.println("5. Exit");
        System.out.print("Select an option: ");
    }
}
