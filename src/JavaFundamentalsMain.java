/**
 * Main class demonstrating Java fundamentals
 * Variables, operators, expressions, statements, blocks, control flow statements
 */
public class JavaFundamentalsMain {
    // Class fields (instance variables)
    private String name;
    private int age;
    private boolean isStudent;
    
    // Static field (class variable)
    public static final String SCHOOL_NAME = "Java Learning Academy";
    
    // Constructor
    public JavaFundamentalsMain(String name, int age, boolean isStudent) {
        this.name = name;        // Assignment statement
        this.age = age;          // Assignment statement
        this.isStudent = isStudent; // Assignment statement
    }
    
    public static void main(String[] args) {
        System.out.println("=== Java Fundamentals Demo ===");
        
        // Create instances to demonstrate concepts
        JavaFundamentalsMain student1 = new JavaFundamentalsMain("Alice", 20, true);
        JavaFundamentalsMain student2 = new JavaFundamentalsMain("Bob", 25, false);
        
        // Demonstrate basic concepts
        student1.demonstrateBasics();
        student2.demonstrateBasics();
        
        // Call other demonstration classes
        VariablesAndOperators.demonstrate();
        ControlFlowStatements.demonstrate();
        ExpressionsAndBlocks.demonstrate();
    }
    
    public void demonstrateBasics() {
        // Block statement containing multiple statements
        {
            System.out.println("\n--- Student Information ---");
            System.out.println("Name: " + this.name);
            System.out.println("Age: " + this.age);
            System.out.println("Is Student: " + this.isStudent);
            System.out.println("School: " + SCHOOL_NAME);
        }
        
        // Simple if-else statement
        if (this.isStudent) {
            System.out.println(this.name + " is currently studying.");
        } else {
            System.out.println(this.name + " is not currently studying.");
        }
        
        // Nested if-else statements
        if (this.age >= 18) {
            if (this.age >= 65) {
                System.out.println(this.name + " is a senior adult.");
            } else {
                System.out.println(this.name + " is an adult.");
            }
        } else {
            System.out.println(this.name + " is a minor.");
        }
    }
}