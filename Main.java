/*
I certify that the Java code I am submitting is all my own work.
None of the code is copied from any source or any person.
I did not use AI to generate the code for my program.
Signed: Patric Oyegade
Date: 12/15/2026
*/

/*
Author: Patric Oyegade
Date: 12/15/2026
Class: Data Structures and Algorithms
Assignment: Final Project
File Name: main.java

Description:
This program uses a linked list to create and manage a music playlist.
It allows users to add, remove, search for, and display songs while
demonstrating linked list operations and node traversal.

References:
https://learn.zybooks.com/zybook/CSPCSS405DuerreFall2026/chapter/11/section/1
*/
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
        ReportGenerator report = new ReportGenerator();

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
                
                // Analyze all words from the file
                analyzer.analyze(words);
                System.out.println("File processed successfully!");
                break;
            // Handle invalid file paths and read errors 
            } catch (IOException | InvalidPathException e) {
                System.out.println("Error: Unable to read the file.");
                System.out.println("Please enter a valid file path.");
            }
        }
        // Controls the menu loop
        boolean running = true;

        while (running) {

            // Display available options in Menu
            displayMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                    
                
                case "1":
                    report.displayStatistics(analyzer);
                     break;

                case "2":
                    report.displayFrequencyRanking(analyzer);
                    break;

                case "3":
                    report.displayAlphabeticalWords(analyzer);
                    break;

                case "4":
                    System.out.print("Enter a word to search: ");
                    String word = scanner.nextLine().trim();
                    report.displaySearchResult(analyzer, word);
                    break;


                case "5":
                    
                    // Exit the program
                    running = false;
                    System.out.println("Thank you for using the analyzer!");
                    break;

                default:
                    // Display incorrect option choice
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    /**
     * Description: Displays the available menu options.
     * Allows the user to select different types analysis and 
     * and search function within the application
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
