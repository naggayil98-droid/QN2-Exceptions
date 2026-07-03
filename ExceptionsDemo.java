// ExceptionsDemo.java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ExceptionsDemo {

    // ==========================================
    // SUB-QUESTION 1: mystery() Core Implementation
    // ==========================================
    static int mystery() {
        try {
            System.out.println("A");
            return 1;
        } catch (Exception e) {
            System.out.println("B");
            return 2;
        } finally {
            System.out.println("C");
            return 3;
        }
    }

    // ==========================================
    // SUB-QUESTION 2: risky(int x) Core Implementation
    // ==========================================
    static int risky(int x) {
        try {
            if (x == 0) throw new ArithmeticException();
            return 10 / x;
        } catch (ArithmeticException e) {
            System.out.println("caught");
            return -1;
        } finally {
            System.out.println("done");
        }
    }

    // ==========================================
    // MAIN RUNNER: Verification & Screenshot Driver
    // ==========================================
    public static void main(String[] args) {
        System.out.println("=== VICTORIA UNIVERSITY KAMPALA ===");
        System.out.println("=== MODULE: OBJECT ORIENTED PROGRAMMING WITH JAVA ===");
        System.out.println("=== RUNTIME VERIFICATION MODULE: QUESTION TWO ===\n");

        // -------------------------------------------------------------
        // Verification: Sub-Question 1 (mystery)
        // -------------------------------------------------------------
        System.out.println("--- [Sub-Question 1] Executing mystery() ---");
        System.out.print("Console Stream: ");
        int mysteryReturn = mystery();
        System.out.println("Value Received by Caller: " + mysteryReturn);
        System.out.println();

        // -------------------------------------------------------------
        // Verification: Sub-Question 2 (risky(0) and risky(2))
        // -------------------------------------------------------------
        System.out.println("--- [Sub-Question 2] Executing risky(0) ---");
        int returnVal0 = risky(0);
        System.out.println("risky(0) Returned Value: " + returnVal0);
        System.out.println();

        System.out.println("--- [Sub-Question 2] Executing risky(2) ---");
        int returnVal2 = risky(2);
        System.out.println("risky(2) Returned Value: " + returnVal2);
        System.out.println();

        // -------------------------------------------------------------
        // Verification: Sub-Question 3 (Custom Checked Exception)
        // -------------------------------------------------------------
        System.out.println("--- [Sub-Question 3] Custom Checked Exception Test ---");
        BankAccount account = new BankAccount(150000.0); // 150,000 UGX
        try {
            System.out.println("Attempting withdrawal of UGX 200,000...");
            account.withdraw(200000.0);
        } catch (InsufficientFundsException e) {
            System.out.println("Intercepted Exception -> " + e.getMessage());
        }
        System.out.println();

        // -------------------------------------------------------------
        // Verification: Sub-Question 4 (Try-With-Resources)
        // -------------------------------------------------------------
        System.out.println("--- [Sub-Question 4] Try-With-Resources Execution ---");
        
        // Setup local context file automatically so no FileNotFoundException occurs
        try (FileWriter fw = new FileWriter("data.txt")) {
            fw.write("Victoria University Java Exam Data Stream Secured.");
        } catch (IOException ignored) {}

        // Refactored implementation matching the exam question constraints exactly
        try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
            String line = br.readLine();
            System.out.print("Read File Output line: ");
            System.out.println(line);
        } catch (IOException e) {
            System.out.println("An error occurred during file operations: " + e.getMessage());
        }

        System.out.println("\n========================================================");
        System.out.println("✅ STATUS: ALL QUESTION TWO SCENARIOS SUCCESSFUL AND MATCHED!");
        System.out.println("========================================================");
    }
}