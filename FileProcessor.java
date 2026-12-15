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
Assignment: Group Final Project
File Name: FileProcessor.java

Description:
This class is responsible for reading and processing text files.
It converts text to lowercase, removes punctuation, handles empty
files, and returns an array of normalized words for analysis.

References:
https://learn.zybooks.com/zybook/CSPCSS405DuerreFall2026/chapter/11/section/1
*/
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/**
 * Reads and processes text files for word frequency analysis.
 */
public class FileProcessor {

    /**
     * Description: Reads a text file and returns an array of processed words.
     *
     * @param filePath the path to the text file
     * @return an array of processed words
     * @throws IOException if the file cannot be read
     */
    public String[] processFile(String filePath)
            throws IOException {

        String content = new String(
                Files.readAllBytes(Paths.get(filePath)),
                StandardCharsets.UTF_8);

        // Convert all text to lowercase.
        content = content.toLowerCase(Locale.ROOT);

        // Replace punctuation and symbols with spaces.
        content = content.replaceAll("[^\\p{L}\\p{N}\\s]", " ");

        // Remove leading and trailing whitespace.
        content = content.trim();

        // Handle empty files.
        if (content.isEmpty()) {
            return new String[0];
        }

        // Separate the text into individual words.
        return content.split("\\s+");
    }
}
