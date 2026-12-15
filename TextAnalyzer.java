/*
 * I certify that the Java code I am submitting is all my own work.
* None of the code is copied from any source or any person.
* I did not use AI to generate the code for my program.
* Signed: Trevis Tonan
* Date: 12/12/2026
 *
 * Author: Trevis Tonan
 * Course: CSS405 - Data Structures and Algorithms
 * Group project 
 * Date: December 12, 2026
 */

import java.util.ArrayList;
import java.util.Locale;

/**
 * Analyzes processed text using an AVL Tree.
 * Provides word counts, frequency rankings, and word searches.
 *
 * @author Trevis Tonan
 */
public class TextAnalyzer {

    private AVLTree tree;
    private int totalWordCount;

    /**
     * Constructs a new TextAnalyzer.
     */
    public TextAnalyzer() {
        tree = new AVLTree();
        totalWordCount = 0;
    }

    /**
     * Processes an array of words and stores them in the AVL Tree.
     *
     * @param words the array of processed words
     */
    public void analyze(String[] words) {
        tree = new AVLTree();
        totalWordCount = 0;

        if (words == null) {
            return;
        }

        for (String word : words) {
            if (word != null && !word.trim().isEmpty()) {
                word = word.trim().toLowerCase(Locale.ROOT);
                tree.insert(word);
                totalWordCount++;
            }
        }
    }

    /**
     * Returns the total number of words.
     *
     * @return the total word count
     */
    public int getTotalWordCount() {
        return totalWordCount;
    }

    /**
     * Returns the number of unique words.
     *
     * @return the unique word count
     */
    public int getUniqueWordCount() {
        return tree.getUniqueWordCount();
    }

    /**
     * Searches for a specific word and returns its frequency.
     *
     * @param word the word to search for
     * @return the frequency or zero if the word is not found
     */
    public int searchWord(String word) {
        if (word == null) {
            return 0;
        }

        return tree.search(word.trim().toLowerCase(Locale.ROOT));
    }

    /**
     * Returns all words in alphabetical order.
     *
     * @return the alphabetically sorted list of nodes
     */
    public ArrayList<Node> getWordsAlphabetically() {
        return tree.getWordsAlphabetically();
    }

    /**
     * Returns words ranked from highest to lowest frequency.
     * Words with equal frequencies are sorted alphabetically.
     *
     * @return the frequency-ranked list of nodes
     */
    public ArrayList<Node> getWordsByFrequency() {
        ArrayList<Node> words = tree.getWordsAlphabetically();

        words.sort((a, b) -> {
            int comparison = Integer.compare(
                    b.getFrequency(), a.getFrequency());

            if (comparison == 0) {
                return a.getWord().compareTo(b.getWord());
            }

            return comparison;
        });

        return words;
    }
}


/*
 * References:
 *
 * GeeksforGeeks. (n.d.). AVL tree program in Java.
 * https://www.geeksforgeeks.org/java/avl-tree-program-in-java/
 *
 * GeeksforGeeks. (n.d.). Deletion in an AVL tree.
 * https://www.geeksforgeeks.org/dsa/deletion-in-an-avl-tree/
 *
 * Sedgewick, R., & Wayne, K. (n.d.).
 * Java algorithms and clients.
 * https://algs4.cs.princeton.edu/code/
 *
 * zyBooks. (n.d.). Data Structures and Algorithms.
 * https://www.zybooks.com/
 *
 * Course notes: the notes from class
 */
