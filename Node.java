
/**
 * Represents a node in the AVL Tree.
 * Stores a word, its frequency, height, and child references.
 *
 * @author Trevis Tonan
 */
public class Node {

    String word;
    int frequency;
    int height;
    Node left;
    Node right;

    /**
     * Creates a new node with the specified word.
     *
     * @param word the word to store
     */
    public Node(String word) {
        this.word = word;
        this.frequency = 1;
        this.height = 1;
        this.left = null;
        this.right = null;
    }

    /**
     * Returns the stored word.
     *
     * @return the word
     */
    public String getWord() {
        return word;
    }

    /**
     * Returns the word frequency.
     *
     * @return the frequency
     */
    public int getFrequency() {
        return frequency;
    }
}
