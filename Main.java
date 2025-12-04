import java.io.*;
import java.nio.file.*;
import java.util.List;
import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) {

        // Files you want to process (these will be overwritten)
        String file1 = "bookOne.txt";
        String file2 = "bookTwo.txt";

        long startTime = System.currentTimeMillis();

        // 2-thread executor for processing two files at once
        ExecutorService executor = Executors.newFixedThreadPool(2);

        // Two parallel tasks
        Callable<Void> taskA = () -> {
            processFileInPlace(file1);
            return null;
        };

        Callable<Void> taskB = () -> {
            processFileInPlace(file2);
            return null;
        };

        try {
            // Run both tasks and wait for them to finish
            executor.invokeAll(List.of(taskA, taskB));
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            executor.shutdown();
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Finished in " + (endTime - startTime) + " ms");
    }


    /**
     * Reads a file, writes a capitalized version to a temporary file,
     * then replaces the original file in a safe, atomic operation.
     */
    public static void processFileInPlace(String filePath) {
        Path original = Paths.get(filePath);
        Path temp = Paths.get(filePath + ".tmp");

        try (BufferedReader reader = Files.newBufferedReader(original);
             BufferedWriter writer = Files.newBufferedWriter(temp)) {

            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line.toUpperCase());
                writer.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Replace the original file with the capitalized temp file
        try {
            Files.move(temp, original, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}