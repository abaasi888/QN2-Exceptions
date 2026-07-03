

import java.io.*;

public class Main_ExceptionDemo {
    
    public static void main(String[] args) throws IOException {
        System.out.println("========================================");
        System.out.println("QUESTION 2: EXCEPTIONS AND RESOURCES");
        System.out.println("OOP Exam June 2026");
        System.out.println("========================================\n");
        
        // ==========================================
        // PART A: Return vs Finally
        // ==========================================
        System.out.println("PART A: RETURN VS FINALLY");
        System.out.println("-".repeat(50));
        
        try {
            int result = testFinally();
            System.out.println("Result: " + result);
            System.out.println("Explanation: The finally block's return overrides the try block's return");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println("\nExpected Output for Part A:");
        System.out.println("  FINAL DECREE: 'The finally block speaks last!'");
        System.out.println("  Result: 20");
        
        // ==========================================
        // PART B: Risky Method
        // ==========================================
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PART B: RISKY METHOD");
        System.out.println("-".repeat(50));
        
        System.out.println("\nTesting risky(0):");
        int result0 = risky(0);
        System.out.println("Returned: " + result0);
        
        System.out.println("\nTesting risky(2):");
        int result2 = risky(2);
        System.out.println("Returned: " + result2);
        
        System.out.println("\nExpected Output for risky(0):");
        System.out.println("  CAUGHT ERROR: Cannot divide by zero!");
        System.out.println("  Falling back to -1...");
        System.out.println("  FINALLY: The reset button is pressed");
        System.out.println("  RESET to 0 - starting fresh!");
        System.out.println("  Returned: 0");
        
        System.out.println("\nExpected Output for risky(2):");
        System.out.println("  Trying: 10 / 2");
        System.out.println("  FINALLY: The reset button is pressed");
        System.out.println("  RESET to 0 - starting fresh!");
        System.out.println("  Returned: 0");
        
        // ==========================================
        // PART C: Custom Exception
        // ==========================================
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PART C: CUSTOM EXCEPTION");
        System.out.println("-".repeat(50));
        
        try {
            System.out.println("\nCreating Financial Guardian for Grace with UGX 500,000");
            FinancialGuardian guardian = new FinancialGuardian("Grace", 500000);
            
            System.out.println("\nAttempting withdrawal of UGX 100,000:");
            guardian.withdraw(100000);
            
            System.out.println("\nAttempting withdrawal of UGX 1,000,000:");
            guardian.withdraw(1000000);
            
        } catch (FinancialPoliceException e) {
            System.out.println("\nException caught!");
            System.out.println(e.getMessage());
            System.out.println(e.getDetailedReport());
        }
        
        // ==========================================
        // PART D: Try-With-Resources
        // ==========================================
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PART D: TRY-WITH-RESOURCES");
        System.out.println("-".repeat(50));
        
        System.out.println("\nDemonstrating resource handling:");
        demonstrateTryWithResources();
        
        // ==========================================
        // SUMMARY
        // ==========================================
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
    
    // ==========================================
    // PART A HELPER METHODS
    // ==========================================
    public static int testFinally() {
        try {
            return 10;
        } finally {
            System.out.println("FINAL DECREE: 'The finally block speaks last!'");
            return 20;
        }
    }
    
    // ==========================================
    // PART B HELPER METHODS
    // ==========================================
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
    
    // ==========================================
    // PART C HELPER CLASSES
    // ==========================================
    static class FinancialPoliceException extends Exception {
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
    
    static class FinancialGuardian {
        private double balance;
        private String ownerName;
        
        public FinancialGuardian(String owner, double initialBalance) {
            this.ownerName = owner;
            this.balance = initialBalance;
        }
        
        public void withdraw(double amount) throws FinancialPoliceException {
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
    
    // ==========================================
    // PART D HELPER METHODS
    // ==========================================
    public static void demonstrateTryWithResources() throws IOException {
        String testFile = "temp_test.txt";
        
        // Create test file
        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(testFile))) {
            writer.write("Line 1: Hello");
            writer.newLine();
            writer.write("Line 2: World");
        }
        
        System.out.println("\nUsing try-with-resources to read file:");
        try (BufferedReader reader = Files.newBufferedReader(Path.of(testFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("  " + line);
            }
            System.out.println("File read successfully, resources closed automatically!");
        }
        
        // Clean up
        Files.deleteIfExists(Path.of(testFile));
        System.out.println("Test file cleaned up!");
    }
}