

import java.util.*;

public class PartC_CustomException {
    
    /**
     * INSUFFICIENT FUNDS EXCEPTION - "The Financial Police"
     * A checked exception that demands attention
     */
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
        
        public double getRequested() { return requestedAmount; }
        public double getAvailable() { return availableAmount; }
        public String getCustomerName() { return customerName; }
    }
    
    /**
     * PAYMENT SYSTEM - "The Financial Guardian"
     * Uses checked exception to enforce financial rules
     */
    static class FinancialGuardian {
        private double balance;
        private String ownerName;
        
        public FinancialGuardian(String owner, double initialBalance) {
            this.ownerName = owner;
            this.balance = initialBalance;
            System.out.printf("Financial Guardian created for %s with UGX %.2f%n", 
                             owner, balance);
        }
        
        public void withdraw(double amount) throws FinancialPoliceException {
            System.out.printf("Attempting withdrawal: UGX %.2f%n", amount);
            
            if (amount <= 0) {
                System.out.println("Invalid withdrawal amount!");
                return;
            }
            
            if (amount > balance) {
                // The police are called!
                throw new FinancialPoliceException(ownerName, amount, balance);
            }
            
            balance -= amount;
            System.out.printf("Withdrawal successful! New balance: UGX %.2f%n", balance);
        }
        
        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.printf("Deposit successful! New balance: UGX %.2f%n", balance);
            }
        }
        
        public double getBalance() { return balance; }
    }
    
    /**
     * Exception Education - Explains Checked vs Unchecked
     */
    static class ExceptionEducation {
        
        // Checked Exception - Must be handled
        public void checkedExample() throws FinancialPoliceException {
            throw new FinancialPoliceException("John", 1000, 500);
        }
        
        // Unchecked Exception - May be handled
        public void uncheckedExample() {
            throw new ArithmeticException("Division by zero");
        }
        
        public static void explainDifferences() {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("CHECKED vs UNCHECKED EXCEPTIONS");
            System.out.println("=".repeat(50));
            
            System.out.println("\nCHECKED EXCEPTIONS:");
            System.out.println("  - Must be handled at compile time");
            System.out.println("  - Use try-catch or declare with 'throws'");
            System.out.println("  - Extend Exception class");
            System.out.println("  - Examples: IOException, SQLException, ClassNotFoundException");
            System.out.println("  - Like a mandatory safety check");
            
            System.out.println("\nUNCHECKED EXCEPTIONS:");
            System.out.println("  - May be handled but not required");
            System.out.println("  - Occur at runtime");
            System.out.println("  - Extend RuntimeException class");
            System.out.println("  - Examples: NullPointerException, ArithmeticException, ArrayIndexOutOfBoundsException");
            System.out.println("  - Like a roll of dice - may happen anytime");
            
            System.out.println("\nKEY DIFFERENCE:");
            System.out.println("  Checked = Plan for it! | Unchecked = Be prepared!");
            System.out.println("=".repeat(50));
        }
    }
    
    public static void demonstrate() {
        System.out.println("\n========================================");
        System.out.println("PART C: THE FINANCIAL POLICE DEPARTMENT");
        System.out.println("========================================\n");
        
        FinancialGuardian guardian = new FinancialGuardian("Grace", 500000);
        
        // Normal transaction
        System.out.println("\n--- NORMAL TRANSACTION ---");
        try {
            guardian.withdraw(100000);
        } catch (FinancialPoliceException e) {
            System.out.println(e.getMessage());
            System.out.println(e.getDetailedReport());
        }
        
        // Invalid transaction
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
        
        // Educational segment
        ExceptionEducation.explainDifferences();
    }
}