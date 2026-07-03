/**
 * COMPLETE EXCEPTION DEMONSTRATION - QUESTION 2
 * OOP Exam June 2026 - Faculty of Science and Technology
 */

import java.io.*;
import java.nio.file.*;

// ============================================
// PART A: EXCEPTION OUTPUT ANALYSIS
// ============================================

class PartA_ExceptionOutput {
    
    static class TheReturnDilemma {
        public int testFinally() {
            try {
                return 10;
            } finally {
                System.out.println("FINAL DECREE: 'The finally block speaks last!'");
                return 20;
            }
        }
        
        public static void demonstrate() {
            TheReturnDilemma dilemma = new TheReturnDilemma();
            System.out.println("\n========================================");
            System.out.println("PART A: THE BATTLE OF RETURN VS FINALLY");
            System.out.println("========================================\n");
            
            int result = dilemma.testFinally();
            System.out.println("Result returned: " + result);
            
            System.out.println("\nEXPLANATION:");
            System.out.println("  - The try block wanted to return: 10");
            System.out.println("  - The finally block said: 'Return 20 instead!'");
            System.out.println("  - The JVM obeys the finally block");
            System.out.println("  - Therefore, the method returns: 20");
            System.out.println("\nKEY INSIGHT: The finally block's return always wins!");
        }
    }
    
    public static void demonstrate() {
        TheReturnDilemma.demonstrate();
    }
}

// ============================================
// PART B: RISKY METHOD ANALYSIS
// ============================================

class PartB_RiskyMethod {
    
    static class TheDecider {
        public static int risky(int n) {
            try {
                if (n == 0) {
                    throw new Exception("Cannot divide by zero!");
                }
                System.out.println("Trying: 10 / " + n);
                return 10 / n;
            } catch (Exception e) {
                System.out.println("CAUGHT ERROR: " + e.getMessage());
                System.out.println("Falling back to -1...");
                return -1;
            } finally {
                System.out.println("FINALLY: The reset button is pressed");
                System.out.println("RESET to 0 - starting fresh!");
                return 0;
            }
        }
        
        public static void demonstrate() {
            System.out.println("\n========================================");
            System.out.println("PART B: THE DECIDER IN ACTION");
            System.out.println("========================================\n");
            
            System.out.println("CALL: risky(0) - Division by zero");
            System.out.println("-".repeat(40));
            int result0 = risky(0);
            System.out.println("Final result: " + result0);
            
            System.out.println("\n" + "=".repeat(40));
            System.out.println("\nCALL: risky(2) - Normal division");
            System.out.println("-".repeat(40));
            int result2 = risky(2);
            System.out.println("Final result: " + result2);
            
            System.out.println("\n" + "=".repeat(40));
            System.out.println("KEY INSIGHTS:");
            System.out.println("  1. The finally block ALWAYS executes");
            System.out.println("  2. The finally block's return overrides everything");
            System.out.println("  3. Both calls return 0 because of finally");
            System.out.println("=".repeat(40));
        }
    }
    
    public static void demonstrate() {
        TheDecider.demonstrate();
    }
}

// ============================================
// PART C: CUSTOM EXCEPTION
// ============================================

class FinancialPoliceException extends Exception {
    private final double requestedAmount;
    private final double availableAmount;
    private final String customerName;
    
    public FinancialPoliceException(String customer, double requested, double available) {
        super(String.format(
            "FINANCIAL POLICE ALERT: %s attempted to withdraw UGX %.2f but only has UGX %.2f",
            customer, requested, available
        ));
        this.requestedAmount = requested;
        this.availableAmount = available;
        this.customerName = customer;
    }
    
    public String getDetailedReport() {
        return String.format(
            "\nDETAILED REPORT:\n" +
            "  Customer: %s\n" +
            "  Requested: UGX %.2f\n" +
            "  Available: UGX %.2f\n" +
            "  Shortage: UGX %.2f\n" +
            "  Recommendation: Reject transaction",
            customerName, requestedAmount, availableAmount, 
            requestedAmount - availableAmount
        );
    }
}

class FinancialGuardian {
    private double balance;
    private String ownerName;
    
    public FinancialGuardian(String owner, double initialBalance) {
        this.ownerName = owner;
        this.balance = initialBalance;
        System.out.printf("Financial Guardian created for %s with UGX %.2f%n", owner, balance);
    }
    
    public void withdraw(double amount) throws FinancialPoliceException {
        System.out.printf("Attempting withdrawal: UGX %.2f%n", amount);
        
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return;
        }
        
        if (amount > balance) {
            throw new FinancialPoliceException(ownerName, amount, balance);
        }
        
        balance -= amount;
        System.out.printf("Withdrawal successful! New balance: UGX %.2f%n", balance);
    }
}

class PartC_CustomException {
    public static void demonstrate() {
        System.out.println("\n========================================");
        System.out.println("PART C: THE FINANCIAL POLICE DEPARTMENT");
        System.out.println("========================================\n");
        
        FinancialGuardian guardian = new FinancialGuardian("Grace", 500000);
        
        System.out.println("\n--- NORMAL TRANSACTION ---");
        try {
            guardian.withdraw(100000);
        } catch (FinancialPoliceException e) {
            System.out.println(e.getMessage());
            System.out.println(e.getDetailedReport());
        }
        
        System.out.println("\n--- INVALID TRANSACTION ---");
        try {
            System.out.println("Attempting risky transaction...");
            guardian.withdraw(1000000);
        } catch (FinancialPoliceException e) {
            System.out.println("\nEXCEPTION CAUGHT!");
            System.out.println(e.getMessage());
            System.out.println(e.getDetailedReport());
            System.out.println("Transaction rejected by financial police!");
        }
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("CHECKED vs UNCHECKED EXCEPTIONS");
        System.out.println("=".repeat(50));
        System.out.println("\nCHECKED EXCEPTIONS:");
        System.out.println("  - Must be handled at compile time");
        System.out.println("  - Extend Exception class");
        System.out.println("  - Examples: IOException, SQLException");
        System.out.println("  - Like a mandatory safety check");
        System.out.println("\nUNCHECKED EXCEPTIONS:");
        System.out.println("  - May be handled but not required");
        System.out.println("  - Extend RuntimeException class");
        System.out.println("  - Examples: NullPointerException, ArithmeticException");
        System.out.println("  - Like a roll of dice - may happen anytime");
        System.out.println("=".repeat(50));
    }
}

// ============================================
// PART D: TRY-WITH-RESOURCES
// ============================================

class PartD_TryWithResources {
    
    static class TheLeakyReader {
        public void readFile(String filePath) throws IOException {
            System.out.println("LEAKY READER - Resource leak risk!");
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            String line = reader.readLine();
            System.out.println("First line: " + line);
        }
    }
    
    static class TheResponsibleReader {
        public void readFile(String filePath) throws IOException {
            System.out.println("RESPONSIBLE READER - Auto-closing!");
            
            try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
                String line;
                System.out.println("File contents:");
                while ((line = reader.readLine()) != null) {
                    System.out.println("  " + line);
                }
            } catch (IOException e) {
                System.out.println("FILE ERROR: " + e.getMessage());
                throw e;
            }
            System.out.println("Resources automatically cleaned!");
        }
    }
    
    static class TheMultiResourceManager {
        public void processFiles(String inputFile, String outputFile) throws IOException {
            System.out.println("PROCESSING WITH MULTIPLE RESOURCES");
            
            try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
                 BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
                
                String line;
                int count = 0;
                while ((line = reader.readLine()) != null) {
                    writer.write(line);
                    writer.newLine();
                    count++;
                }
                System.out.printf("Copied %d lines from %s to %s%n", count, inputFile, outputFile);
            }
            System.out.println("All resources closed!");
        }
    }
    
    public static void demonstrate() throws IOException {
        System.out.println("\n========================================");
        System.out.println("PART D: TRY-WITH-RESOURCES");
        System.out.println("========================================\n");
        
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
        
        System.out.println("\n--- LEAKY APPROACH ---");
        try {
            TheLeakyReader leaky = new TheLeakyReader();
            leaky.readFile(testFile);
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
        
        System.out.println("\n--- RESPONSIBLE APPROACH ---");
        TheResponsibleReader responsible = new TheResponsibleReader();
        responsible.readFile(testFile);
        
        System.out.println("\n--- MULTIPLE RESOURCES ---");
        String outputFile = "output_data.txt";
        TheMultiResourceManager multi = new TheMultiResourceManager();
        multi.processFiles(testFile, outputFile);
        
        Files.deleteIfExists(Path.of(testFile));
        Files.deleteIfExists(Path.of(outputFile));
        System.out.println("\nTest files cleaned up!");
        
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

// ============================================
// MAIN DEMONSTRATION
// ============================================

public class Complete_ExceptionDemo {
    public static void main(String[] args) throws IOException {
        System.out.println("========================================");
        System.out.println("QUESTION 2: EXCEPTIONS AND RESOURCES");
        System.out.println("OOP Exam June 2026");
        System.out.println("========================================\n");
        
        // PART A
        PartA_ExceptionOutput.demonstrate();
        
        // PART B
        PartB_RiskyMethod.demonstrate();
        
        // PART C
        PartC_CustomException.demonstrate();
        
        // PART D
        PartD_TryWithResources.demonstrate();
        
        // SUMMARY
        System.out.println("\n" + "=".repeat(50));
        System.out.println("SUMMARY");
        System.out.println("-".repeat(50));
        System.out.println("PART A: Return vs Finally - Complete");
        System.out.println("PART B: Risky Method - Complete");
        System.out.println("PART C: Custom Exception - Complete");
        System.out.println("PART D: Try-With-Resources - Complete");
        System.out.println("-".repeat(50));
        System.out.println("All parts completed successfully!");
        System.out.println("=".repeat(50));
    }
}
