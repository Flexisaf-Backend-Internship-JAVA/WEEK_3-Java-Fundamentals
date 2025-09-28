/**
 * Demonstrates the difference between fields and variables in Java
 * Shows instance fields, static fields, local variables, and parameters
 */
public class FieldsVsVariables {
    
    // Instance fields (non-static fields)
    private String instanceField = "I am an instance field";
    protected int protectedField = 42;
    public boolean publicField = true;
    
    // Static fields (class fields)
    private static String staticField = "I am a static field";
    public static final String CONSTANT_FIELD = "I am a constant";
    private static int objectCount = 0;
    
    // Constructor with parameters
    public FieldsVsVariables(String name, int value) {
        // Parameters are a type of local variable
        System.out.println("Constructor parameters: name=" + name + ", value=" + value);
        
        // Local variables in constructor
        String localVar = "Constructor local variable";
        System.out.println(localVar);
        
        // Assigning parameters to fields
        this.instanceField = name; // 'this' distinguishes field from parameter
        this.protectedField = value;
        
        // Increment static field
        objectCount++;
    }
    
    // Method with parameters and local variables
    public void demonstrateVariableTypes(String parameter) {
        // Method parameter
        System.out.println("\n--- Method Parameter ---");
        System.out.println("Parameter value: " + parameter);
        
        // Local variables
        System.out.println("\n--- Local Variables ---");
        int localVariable = 100;
        String anotherLocal = "Method local variable";
        boolean flagLocal = false;
        
        System.out.println("Local variable (int): " + localVariable);
        System.out.println("Local variable (String): " + anotherLocal);
        System.out.println("Local variable (boolean): " + flagLocal);
        
        // Local variable in nested block
        if (localVariable > 50) {
            String nestedLocal = "Nested block variable";
            System.out.println("Nested local variable: " + nestedLocal);
            // Can access method's local variables and parameters
            System.out.println("Accessing parameter from nested block: " + parameter);
        }
        // nestedLocal is not accessible here
        
        // Accessing instance fields
        System.out.println("\n--- Instance Fields (accessed from method) ---");
        System.out.println("Instance field: " + this.instanceField);
        System.out.println("Protected field: " + this.protectedField);
        System.out.println("Public field: " + this.publicField);
        
        // Accessing static fields
        System.out.println("\n--- Static Fields (accessed from method) ---");
        System.out.println("Static field: " + staticField);
        System.out.println("Constant field: " + CONSTANT_FIELD);
        System.out.println("Object count: " + objectCount);
    }
    
    // Static method demonstrating field access
    public static void staticMethodDemo() {
        System.out.println("\n--- Static Method Demo ---");
        
        // Can access static fields directly
        System.out.println("Static field from static method: " + staticField);
        System.out.println("Constant field from static method: " + CONSTANT_FIELD);
        
        // Cannot access instance fields directly - would need an object
        // System.out.println(instanceField); // This would cause compilation error
        
        // But can access instance fields through an object
        FieldsVsVariables obj = new FieldsVsVariables("Static method object", 999);
        System.out.println("Instance field via object: " + obj.instanceField);
        
        // Local variable in static method
        String staticMethodLocal = "Local variable in static method";
        System.out.println("Static method local variable: " + staticMethodLocal);
    }
    
    // Demonstrate variable shadowing
    public void demonstrateShadowing() {
        System.out.println("\n--- Variable Shadowing Demo ---");
        
        // This local variable "shadows" the instance field
        String instanceField = "Local variable shadowing instance field";
        
        System.out.println("Local variable: " + instanceField);
        System.out.println("Instance field (using this): " + this.instanceField);
        
        // Block with more shadowing
        {
            int protectedField = 123; // Shadows the instance field
            System.out.println("Block local variable: " + protectedField);
            System.out.println("Instance field (using this): " + this.protectedField);
        }
    }
    
    // Main method to demonstrate everything
    public static void main(String[] args) {
        System.out.println("=== Fields vs Variables Demo ===");
        
        // Create objects to demonstrate instance fields
        FieldsVsVariables obj1 = new FieldsVsVariables("Object 1", 10);
        FieldsVsVariables obj2 = new FieldsVsVariables("Object 2", 20);
        
        // Demonstrate instance fields are unique per object
        System.out.println("\n--- Instance Field Uniqueness ---");
        System.out.println("obj1 instance field: " + obj1.instanceField);
        System.out.println("obj2 instance field: " + obj2.instanceField);
        System.out.println("obj1 protected field: " + obj1.protectedField);
        System.out.println("obj2 protected field: " + obj2.protectedField);
        
        // Demonstrate static fields are shared
        System.out.println("\n--- Static Field Sharing ---");
        System.out.println("Static field value: " + staticField);
        System.out.println("Object count: " + objectCount);
        
        // Call methods to demonstrate different variable types
        obj1.demonstrateVariableTypes("Hello from main method");
        obj2.demonstrateShadowing();
        
        // Call static method
        staticMethodDemo();
        
        // Demonstrate final fields (constants)
        System.out.println("\n--- Constant Field ---");
        System.out.println("Constant that cannot be changed: " + CONSTANT_FIELD);
        // CONSTANT_FIELD = "New value"; // This would cause compilation error
    }
}