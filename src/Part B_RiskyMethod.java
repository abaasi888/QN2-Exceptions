

public class PartB_RiskyMethod {
    
    /**
     * RISKY METHOD - "The Ultimate Decision Maker"
     * Like a judge who always has the final word via finally
     */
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
                return 0; // Always resets to zero
            }
        }
        
        public static void demonstrate() {
            System.out.println("\n========================================");
            System.out.println("PART B: THE DECIDER IN ACTION");
            System.out.println("========================================\n");
            
            // Test risky(0) - division by zero
            System.out.println("CALL: risky(0)");
            System.out.println("Case: Dividing by zero (ERROR)");
            System.out.println("-".repeat(40));
            int result0 = risky(0);
            System.out.println("Final result: " + result0);
            
            System.out.println("\nExpected Output for risky(0):");
            System.out.println("  CAUGHT ERROR: Cannot divide by zero!");
            System.out.println("  Falling back to -1...");
            System.out.println("  FINALLY: The reset button is pressed");
            System.out.println("  RESET to 0 - starting fresh!");
            System.out.println("  Final result: 0");
            
            // Test risky(2) - normal execution
            System.out.println("\n" + "=".repeat(40));
            System.out.println("\nCALL: risky(2)");
            System.out.println("Case: Normal division");
            System.out.println("-".repeat(40));
            int result2 = risky(2);
            System.out.println("Final result: " + result2);
            
            System.out.println("\nExpected Output for risky(2):");
            System.out.println("  Trying: 10 / 2");
            System.out.println("  FINALLY: The reset button is pressed");
            System.out.println("  RESET to 0 - starting fresh!");
            System.out.println("  Final result: 0");
            
            System.out.println("\n" + "=".repeat(40));
            System.out.println("KEY INSIGHTS:");
            System.out.println("  1. The finally block ALWAYS executes");
            System.out.println("  2. The finally block's return overrides everything");
            System.out.println("  3. Even if an exception occurs, finally wins!");
            System.out.println("  4. Both calls return 0 because of finally");
            System.out.println("=".repeat(40));
        }
    }
    
    public static void demonstrate() {
        TheDecider.demonstrate();
    }
}