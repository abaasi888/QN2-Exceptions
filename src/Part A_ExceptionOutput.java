
public class PartA_ExceptionOutput {
    
    /**
     * THE DILEMMA - "The Case of the Unfaithful Return"
     * Like a messenger who gets overridden by the king's final decree
     */
    static class TheReturnDilemma {
        
        public int testFinally() {
            try {
                // The messenger initially carries "10"
                return 10;
            } finally {
                // But the king (finally) overrides with "20"
                System.out.println("FINAL DECREE: 'The finally block speaks last!'");
                return 20; // The king's word is final
            }
        }
        
        // Demonstration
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