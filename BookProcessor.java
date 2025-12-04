import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class BookProcessor {
    public static void main(String[] args) {
        try {
            long startTime = System.currentTimeMillis();

            // Read first book
            String book1 = new String(Files.readAllBytes(Paths.get("bookOne.txt")));
            // Process the text (example: uppercase all letters)
            String processedBook1 = book1.toUpperCase();
            // Write to a new file
            Files.write(Paths.get("bookOne_processed.txt"), processedBook1.getBytes());

            // Read second book
            String book2 = new String(Files.readAllBytes(Paths.get("bookTwo.txt")));
            String processedBook2 = book2.toUpperCase();
            Files.write(Paths.get("bookTwo_processed.txt"), processedBook2.getBytes());

            long endTime = System.currentTimeMillis();
            System.out.println("Processing completed in " + (endTime - startTime) + " milliseconds.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
