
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
     * Reads a text file and returns an array of processed words.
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
