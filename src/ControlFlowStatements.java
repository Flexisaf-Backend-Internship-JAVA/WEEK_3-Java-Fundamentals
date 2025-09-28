/**
 * Demonstrates control flow statements in Java
 * if-else, switch, loops (for, while, do-while)
 */
public class ControlFlowStatements {
    
    public static void demonstrate() {
        System.out.println("\n=== Control Flow Statements Demo ===");
        
        // Simple if-else statements
        demonstrateIfElse();
       
        // Switch statements
        demonstrateSwitch();
        
        // Loop statements
        demonstrateLoops();
        
        // Nested control structures
        demonstrateNestedStructures();
    }
    
    private static void demonstrateIfElse() {
        System.out.println("\n--- If-Else Statements ---");
        
        int score = 85;
        
        // Simple if statement
        if (score >= 90) {
            System.out.println("Grade: A - Excellent!");
        }
        
        // If-else statement
        if (score >= 60) {
            System.out.println("Status: Passed");
        } else {
            System.out.println("Status: Failed");
        }
        
        // If-else if-else ladder
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else if (score >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }
        
        // Nested if statements
        boolean isStudent = true;
        int age = 20;
        
        if (isStudent) {
            if (age >= 18) {
                System.out.println("Adult student - eligible for evening classes");
            } else {
                System.out.println("Minor student - daytime classes only");
            }
        } else {
            System.out.println("Not a student");
        }
    }
    
    private static void demonstrateSwitch() {
        System.out.println("\n--- Switch Statements ---");
        
        int dayOfWeek = 3;
        String dayName;
        
        // Traditional switch statement
        switch (dayOfWeek) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Invalid day";
                break;
        }
        System.out.println("Day " + dayOfWeek + " is: " + dayName);
        
        // Switch with multiple cases
        char grade = 'B';
        switch (grade) {
            case 'A':
            case 'a':
                System.out.println("Excellent performance!");
                break;
            case 'B':
            case 'b':
                System.out.println("Good performance!");
                break;
            case 'C':
            case 'c':
                System.out.println("Average performance!");
                break;
            case 'D':
            case 'd':
                System.out.println("Below average performance!");
                break;
            case 'F':
            case 'f':
                System.out.println("Failed!");
                break;
            default:
                System.out.println("Invalid grade!");
                break;
        }
    }
    
    private static void demonstrateLoops() {
        System.out.println("\n--- Loop Statements ---");
        
        // For loop
        System.out.println("For loop (1 to 5):");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Enhanced for loop (for-each)
        System.out.println("Enhanced for loop with array:");
        int[] numbers = {10, 20, 30, 40, 50};
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
        
        // While loop
        System.out.println("While loop (countdown from 5):");
        int countdown = 5;
        while (countdown > 0) {
            System.out.print(countdown + " ");
            countdown--;
        }
        System.out.println("Blast off!");
        
        // Do-while loop
        System.out.println("Do-while loop (at least one iteration):");
        int x = 10;
        do {
            System.out.println("x = " + x);
            x--;
        } while (x > 12); // Condition is false, but executes once
        
        // Break and continue statements
        System.out.println("Loop with break and continue:");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                continue; // Skip iteration when i = 5
            }
            if (i == 8) {
                break; // Exit loop when i = 8
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }
    
    private static void demonstrateNestedStructures() {
        System.out.println("\n--- Nested Control Structures ---");
        
        // Nested loops to create a multiplication table
        System.out.println("Multiplication table (3x3):");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print((i * j) + "\t");
            }
            System.out.println(); // New line after each row
        }
        
        // Complex nested if-else with logical operators
        int temperature = 25;
        boolean isRaining = false;
        boolean isWeekend = true;
        
        if (temperature > 20) {
            if (isRaining) {
                System.out.println("It's warm but raining - stay indoors");
            } else {
                if (isWeekend) {
                    System.out.println("Perfect weather for outdoor weekend activities!");
                } else {
                    System.out.println("Nice weather for a lunch break outside");
                }
            }
        } else {
            System.out.println("Too cold for outdoor activities");
        }
    }
}