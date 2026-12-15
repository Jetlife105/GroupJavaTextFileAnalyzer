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

/**
 * Implements an AVL Tree for storing words and their frequencies.
 * Maintains balance through left and right rotations.
 *
 * @author Trevis Tonan
 */
public class AVLTree {

    private Node root;

    /**
     * Returns the height of a node.
     *
     * @param node the node to check
     * @return the height of the node
     */
    private int height(Node node) {
        return node == null ? 0 : node.height;
    }

    /**
     * Calculates the balance factor of a node.
     *
     * @param node the node to check
     * @return the difference between subtree heights
     */
    private int getBalance(Node node) {
        if (node == null) {
            return 0;
        }

        return height(node.left) - height(node.right);
    }

    /**
     * Updates the height of a node.
     *
     * @param node the node to update
     */
    private void updateHeight(Node node) {
        node.height = 1 + Math.max(
                height(node.left), height(node.right));
    }

    /**
     * Performs a right rotation.
     *
     * @param y the unbalanced node
     * @return the new subtree root
     */
    private Node rotateRight(Node y) {
        Node x = y.left;
        Node temp = x.right;

        x.right = y;
        y.left = temp;

        updateHeight(y);
        updateHeight(x);

        return x;
    }

    /**
     * Performs a left rotation.
     *
     * @param x the unbalanced node
     * @return the new subtree root
     */
    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node temp = y.left;

        y.left = x;
        x.right = temp;

        updateHeight(x);
        updateHeight(y);

        return y;
    }

    /**
     * Inserts a word into the AVL Tree.
     *
     * @param word the word to insert
     */
    public void insert(String word) {
        if (word == null || word.isEmpty()) {
            return;
        }

        root = insert(root, word);
    }

    /**
     * Recursively inserts a word and balances the tree.
     *
     * @param node the current node
     * @param word the word to insert
     * @return the updated subtree root
     */
    private Node insert(Node node, String word) {

        if (node == null) {
            return new Node(word);
        }

        int comparison = word.compareTo(node.word);

        if (comparison < 0) {
            node.left = insert(node.left, word);
        } else if (comparison > 0) {
            node.right = insert(node.right, word);
        } else {
            node.frequency++;
            return node;
        }

        updateHeight(node);

        int balance = getBalance(node);

        // Left-Left case
        if (balance > 1 && getBalance(node.left) >= 0) {
            return rotateRight(node);
        }

        // Right-Right case
        if (balance < -1 && getBalance(node.right) <= 0) {
            return rotateLeft(node);
        }

        // Left-Right case
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // Right-Left case
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    /**
     * Searches for a word in the tree.
     *
     * @param word the word to search for
     * @return the word frequency or zero if not found
     */
    public int search(String word) {
        if (word == null) {
            return 0;
        }

        Node current = root;

        while (current != null) {
            int comparison = word.compareTo(current.word);

            if (comparison == 0) {
                return current.frequency;
            } else if (comparison < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return 0;
    }

    /**
     * Returns all words in alphabetical order.
     *
     * @return an ArrayList containing the tree nodes
     */
    public ArrayList<Node> getWordsAlphabetically() {
        ArrayList<Node> words = new ArrayList<>();
        inOrder(root, words);
        return words;
    }

    /**
     * Performs an in-order traversal of the tree.
     *
     * @param node the current node
     * @param words the list used to collect nodes
     */
    private void inOrder(Node node, ArrayList<Node> words) {
        if (node != null) {
            inOrder(node.left, words);
            words.add(node);
            inOrder(node.right, words);
        }
    }

    /**
     * Returns the number of unique words.
     *
     * @return the number of nodes in the tree
     */
    public int getUniqueWordCount() {
        return countNodes(root);
    }

    /**
     * Recursively counts the nodes in the tree.
     *
     * @param node the current node
     * @return the number of nodes
     */
    private int countNodes(Node node) {
        if (node == null) {
            return 0;
        }

        return 1 + countNodes(node.left)
                + countNodes(node.right);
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

