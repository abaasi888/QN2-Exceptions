

import java.io.*;
import java.nio.file.*;

public class PartD_TryWithResources {
    
    /**
     * THE RESPONSIBLE FILE HANDLER - "The Automatic Cleaner"
     * Always cleans up after itself, no matter what!
     */
    static class TheResponsibleFileHandler {
        
        // BAD PRACTICE - The Leaky Approach
        static class TheLeakyReader {
            public void readFile(String filePath) throws IOException {
                System.out.println("LEAKY READER - Resource leak risk!");
                BufferedReader reader = new BufferedReader(new FileReader(filePath));
                String line = reader.readLine();
                System.out.println("First line: " + line);
                // OOPS! If an exception occurs here, reader is never closed!
                // reader.close(); // Not guaranteed to run
            }
        }
        
        // GOOD PRACTICE - The Responsible Approach
        static class TheResponsibleReader {
            public void readFile(String filePath) throws IOException {
                System.out.println("RESPONSIBLE READER - Auto-closing!");
                
                // Try-with-resources guarantees closure
                try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
                    String line;
                    System.out.println("File contents:");
                    while ((line = reader.readLine()) != null) {
                        System.out.println("  " + line);
                    }
                    // reader is automatically closed here, even if exception occurs!
                } catch (IOException e) {
                    System.out.println("FILE ERROR: " + e.getMessage());
                    throw e; // Can still propagate
                }
                System.out.println("Resources automatically cleaned!");
            }
        }
        
        // MULTIPLE RESOURCES
        static class TheMultiResourceManager {
            public void processFiles(String inputFile, String outputFile) throws IOException {
                System.out.println("PROCESSING WITH MULTIPLE RESOURCES");
                
                // Multiple resources declared - closed in reverse order
                try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
                     BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
                    
                    String line;
                    int count = 0;
                    while ((line = reader.readLine()) != null) {
                        writer.write(line);
                        writer.newLine();
                        count++;
                    }
                    System.out.printf("Copied %d lines from %s to %s%n", 
                                     count, inputFile, outputFile);
                } // Both reader and writer closed automatically
                System.out.println("All resources closed!");
            }
        }
        
        public static void demonstrate() throws IOException {
            System.out.println("\n========================================");
            System.out.println("PART D: TRY-WITH-RESOURCES");
            System.out.println("========================================\n");
            
            // Create a test file
            String testFile = "test_data.txt";
            try (BufferedWriter writer = Files.newBufferedWriter(Path.of(testFile))) {
                writer.write("Line 1: Hello World");
                writer.newLine();
                writer.write("Line 2: Resource management");
                writer.newLine();
                writer.write("Line 3: Try-with-resources is awesome!");
            }
            System.out.println("TEST FILE CREATED: " + testFile);
            System.out.println("-".repeat(50));
            
            // Demonstrate leaky approach
            System.out.println("\n--- LEAKY APPROACH ---");
            try {
                TheLeakyReader leaky = new TheLeakyReader();
                leaky.readFile(testFile);
                System.out.println("WARNING: If an exception occurred, file would leak!");
            } catch (Exception e) {
                System.out.println("Exception: " + e.getMessage());
                System.out.println("Resource may not have been closed!");
            }
            
            // Demonstrate responsible approach
            System.out.println("\n--- RESPONSIBLE APPROACH ---");
            TheResponsibleReader responsible = new TheResponsibleReader();
            responsible.readFile(testFile);
            
            // Demonstrate multiple resources
            System.out.println("\n--- MULTIPLE RESOURCES ---");
            String outputFile = "output_data.txt";
            TheMultiResourceManager multi = new TheMultiResourceManager();
            multi.processFiles(testFile, outputFile);
            
            // Clean up
            Files.deleteIfExists(Path.of(testFile));
            Files.deleteIfExists(Path.of(outputFile));
            System.out.println("\nTest files cleaned up!");
            
            // Key Benefits
            System.out.println("\n" + "=".repeat(50));
            System.out.println("KEY BENEFITS OF TRY-WITH-RESOURCES:");
            System.out.println("=".repeat(50));
            System.out.println("  1. Automatic closure - guaranteed");
            System.out.println("  2. Exception safe - handles errors");
            System.out.println("  3. Clean code - less boilerplate");
            System.out.println("  4. Multiple resources - simple syntax");
            System.out.println("  5. Best practice - always use when possible");
            System.out.println("=".repeat(50));
        }
    }
    
    public static void demonstrate() throws IOException {
        TheResponsibleFileHandler.demonstrate();
    }
}