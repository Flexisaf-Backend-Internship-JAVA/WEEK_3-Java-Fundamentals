/**
 * Demonstrates different types of variables and operators in Java
 */
public class VariablesAndOperators {
    
    // Instance variables (fields)
    private int instanceVar = 100;
    private static int staticVar = 200; // Class variable
    
    public static void demonstrate() {
        System.out.println("\n=== Variables and Operators Demo ===");
        
        // Local variables (different primitive types)
        byte byteVar = 127;           // 8-bit integer
        short shortVar = 32000;       // 16-bit integer  
        int intVar = 2000000;         // 32-bit integer
        long longVar = 9000000000L;   // 64-bit integer
        float floatVar = 3.14f;       // 32-bit floating point
        double doubleVar = 3.14159;   // 64-bit floating point
        char charVar = 'A';           // 16-bit Unicode character
        boolean boolVar = true;       // true or false
        
        // Reference variable
        String stringVar = "Hello Java!";
        
        System.out.println("--- Variable Types ---");
        System.out.println("byte: " + byteVar);
        System.out.println("short: " + shortVar);
        System.out.println("int: " + intVar);
        System.out.println("long: " + longVar);
        System.out.println("float: " + floatVar);
        System.out.println("double: " + doubleVar);
        System.out.println("char: " + charVar);
        System.out.println("boolean: " + boolVar);
        System.out.println("String: " + stringVar);
        
        // Arithmetic operators
        System.out.println("\n--- Arithmetic Operators ---");
        int a = 15, b = 4;
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a + b = " + (a + b));    // Addition
        System.out.println("a - b = " + (a - b));    // Subtraction
        System.out.println("a * b = " + (a * b));    // Multiplication
        System.out.println("a / b = " + (a / b));    // Division
        System.out.println("a % b = " + (a % b));    // Modulus
        
        // Unary operators
        System.out.println("\n--- Unary Operators ---");
        int x = 10;
        System.out.println("Original x: " + x);
        System.out.println("++x (pre-increment): " + (++x));
        System.out.println("x++ (post-increment): " + (x++));
        System.out.println("x after post-increment: " + x);
        System.out.println("--x (pre-decrement): " + (--x));
        System.out.println("x-- (post-decrement): " + (x--));
        System.out.println("x after post-decrement: " + x);
        
        // Assignment operators
        System.out.println("\n--- Assignment Operators ---");
        int y = 20;
        System.out.println("Initial y: " + y);
        y += 5;  // y = y + 5
        System.out.println("After y += 5: " + y);
        y -= 3;  // y = y - 3
        System.out.println("After y -= 3: " + y);
        y *= 2;  // y = y * 2
        System.out.println("After y *= 2: " + y);
        y /= 4;  // y = y / 4
        System.out.println("After y /= 4: " + y);
        
        // Comparison operators
        System.out.println("\n--- Comparison Operators ---");
        int num1 = 10, num2 = 20;
        System.out.println("num1 = " + num1 + ", num2 = " + num2);
        System.out.println("num1 == num2: " + (num1 == num2));  // Equal to
        System.out.println("num1 != num2: " + (num1 != num2));  // Not equal to
        System.out.println("num1 > num2: " + (num1 > num2));    // Greater than
        System.out.println("num1 < num2: " + (num1 < num2));    // Less than
        System.out.println("num1 >= num2: " + (num1 >= num2));  // Greater than or equal
        System.out.println("num1 <= num2: " + (num1 <= num2));  // Less than or equal
        
        // Logical operators
        System.out.println("\n--- Logical Operators ---");
        boolean p = true, q = false;
        System.out.println("p = " + p + ", q = " + q);
        System.out.println("p && q (AND): " + (p && q));
        System.out.println("p || q (OR): " + (p || q));
        System.out.println("!p (NOT): " + (!p));
        System.out.println("!q (NOT): " + (!q));
        
        // Demonstrate instance and static variables
        VariablesAndOperators obj = new VariablesAndOperators();
        System.out.println("\n--- Instance vs Static Variables ---");
        System.out.println("Instance variable: " + obj.instanceVar);
        System.out.println("Static variable: " + staticVar);
    }
}