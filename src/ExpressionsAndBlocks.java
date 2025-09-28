/**
 * Demonstrates expressions, statements, and blocks in Java
 */
public class ExpressionsAndBlocks {
    
    // Class field
    private static int classCounter = 0;
    
    public static void demonstrate() {
        System.out.println("\n=== Expressions and Blocks Demo ===");
        
        demonstrateExpressions();
        demonstrateStatements();
        demonstrateBlocks();
    }
    
    private static void demonstrateExpressions() {
        System.out.println("\n--- Expressions ---");
        
        // Simple expressions
        int a = 5;
        int b = 3;
        
        // Arithmetic expressions
        int sum = a + b;                    // Expression: a + b
        int product = a * b;               // Expression: a * b
        int complexExpr = (a + b) * 2;     // Expression: (a + b) * 2
        
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("Sum expression (a + b): " + sum);
        System.out.println("Product expression (a * b): " + product);
        System.out.println("Complex expression (a + b) * 2: " + complexExpr);
        
        // Boolean expressions
        boolean isGreater = a > b;          // Expression: a > b
        boolean isEqual = a == b;           // Expression: a == b
        boolean logicalExpr = (a > b) && (b > 0); // Expression: (a > b) && (b > 0)
        
        System.out.println("Boolean expression (a > b): " + isGreater);
        System.out.println("Boolean expression (a == b): " + isEqual);
        System.out.println("Logical expression (a > b) && (b > 0): " + logicalExpr);
        
        // String expressions
        String firstName = "John";
        String lastName = "Doe";
        String fullName = firstName + " " + lastName; // String concatenation expression
        
        System.out.println("String expression: " + fullName);
        
        // Method call expressions
        int maxValue = Math.max(a, b);      // Method call expression
        double randomValue = Math.random(); // Method call expression
        
        System.out.println("Method call expression Math.max(a, b): " + maxValue);
        System.out.println("Method call expression Math.random(): " + randomValue);
        
        // Array access expressions
        int[] array = {10, 20, 30, 40, 50};
        int firstElement = array[0];        // Array access expression
        int lastElement = array[array.length - 1]; // Complex array access expression
        
        System.out.println("Array access expression array[0]: " + firstElement);
        System.out.println("Array access expression array[length-1]: " + lastElement);
    }
    
    private static void demonstrateStatements() {
        System.out.println("\n--- Statements ---");
        
        // Declaration statements
        int x;                              // Declaration statement
        String message = "Hello";           // Declaration statement with initialization
        
        // Assignment statements
        x = 10;                             // Assignment statement
        message = message + " World";       // Assignment statement with expression
        
        System.out.println("After assignment statements:");
        System.out.println("x = " + x);
        System.out.println("message = " + message);
        
        // Expression statements (expressions followed by semicolon)
        x++;                                // Expression statement (increment)
        System.out.println("Hello");        // Expression statement (method call)
        Math.random();                      // Expression statement (method call, result ignored)
        
        System.out.println("After expression statements, x = " + x);
        
        // Control flow statements
        if (x > 5) {                        // if statement
            System.out.println("x is greater than 5");
        }
        
        for (int i = 0; i < 3; i++) {       // for statement
            System.out.println("Loop iteration: " + i);
        }
        
        // Return statement (would be used in methods that return values)
        // return value; // This would be a return statement
        
        // Break and continue statements (used in loops)
        for (int i = 0; i < 5; i++) {
            if (i == 2) {
                continue;                   // Continue statement
            }
            if (i == 4) {
                break;                      // Break statement
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }
    
    private static void demonstrateBlocks() {
        System.out.println("\n--- Blocks ---");
        
        // Simple block
        {
            int localVar = 100;
            System.out.println("Inside simple block, localVar = " + localVar);
            // localVar only exists within this block
        }
        // System.out.println(localVar); // This would cause compilation error
        
        // Block with if statement
        int age = 25;
        if (age >= 18) {
            // This entire section is a block
            String status = "Adult";
            int votingAge = 18;
            System.out.println("Status: " + status);
            System.out.println("Voting age: " + votingAge);
            
            // Nested block within if block
            {
                String additionalInfo = "Can vote and work full-time";
                System.out.println("Additional info: " + additionalInfo);
            }
        }
        
        // Block with loop
        System.out.println("For loop with block:");
        for (int i = 1; i <= 3; i++) {
            // This is the block for the for loop
            String loopMessage = "Iteration " + i;
            int squaredValue = i * i;
            System.out.println(loopMessage + ", squared: " + squaredValue);
        }
        
        // Block with try-catch (error handling)
        try {
            // Try block
            int result = 10 / 2;
            System.out.println("Division result: " + result);
        } catch (ArithmeticException e) {
            // Catch block
            System.out.println("Error occurred: " + e.getMessage());
        }
        
        // Static initializer block (executed when class is first loaded)
        classCounter++;
        System.out.println("Class counter value: " + classCounter);
        
        // Demonstrate variable scope in blocks
        demonstrateVariableScope();
    }
    
    private static void demonstrateVariableScope() {
        System.out.println("\n--- Variable Scope in Blocks ---");
        
        int outerVar = 10;
        System.out.println("Outer variable: " + outerVar);
        
        if (true) {
            int innerVar = 20;
            outerVar = 30; // Can access outer variable
            System.out.println("Inside if block - outer variable: " + outerVar);
            System.out.println("Inside if block - inner variable: " + innerVar);
            
            if (true) {
                int nestedVar = 40;
                System.out.println("Nested block - outer: " + outerVar + 
                                 ", inner: " + innerVar + 
                                 ", nested: " + nestedVar);
            }
            // nestedVar is not accessible here
        }
        // innerVar is not accessible here
        System.out.println("After if block - outer variable: " + outerVar);
    }
}