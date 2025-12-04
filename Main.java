// Partner A: Tarun
// Partner B: Jessica
// Date: 12/4/25
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        // Partner A: [Your Name]
        // Partner B: [Partner's Name]
        // Date: [Today's Date]
        // This program reads two large Project Gutenberg books (bookOne.txt and bookTwo.txt),
        // capitalizes all letters in the text (single-threaded),
        // writes the updates to new files, and prints the time taken for processing.

        try {
            long startTime = System.currentTimeMillis();

            // Process first book
            String book1 = new String(Files.readAllBytes(Paths.get("bookOne.txt")));
            String processedBook1 = book1.toUpperCase();
            Files.write(Paths.get("bookOne_processed.txt"), processedBook1.getBytes());

            // Process second book
            String book2 = new String(Files.readAllBytes(Paths.get("bookTwo.txt")));
            String processedBook2 = book2.toUpperCase();
            Files.write(Paths.get("bookTwo_processed.txt"), processedBook2.getBytes());

            long endTime = System.currentTimeMillis();
            System.out.println("Processing completed in " + (endTime - startTime) + " milliseconds.");

        } catch (IOException e) {
            System.out.println("An error occurred while processing the files:");
            e.printStackTrace();
        }
    }
}
