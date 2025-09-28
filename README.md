# Java Fundamentals Learning Project

This project demonstrates core Java concepts including variables, operators, expressions, statements, blocks, and control flow statements.

## Project Structure

```
src/
├── JavaFundamentalsMain.java    # Main class with basic demonstrations
├── VariablesAndOperators.java   # Variables, primitive types, and operators
├── ControlFlowStatements.java   # If-else, switch, loops, and control flow
├── ExpressionsAndBlocks.java    # Expressions, statements, and code blocks
├── FieldsVsVariables.java       # Fields vs local variables and scope
└── README.md                    # This file
```

## Key Concepts Covered

### 1. Variables and Data Types
- **Primitive types**: `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`
- **Reference types**: `String`, arrays, objects
- **Variable scope**: local variables, parameters, instance fields, static fields
- **Variable initialization** and **default values**

### 2. Operators
- **Arithmetic operators**: `+`, `-`, `*`, `/`, `%`
- **Unary operators**: `++`, `--`, `+`, `-`, `!`
- **Assignment operators**: `=`, `+=`, `-=`, `*=`, `/=`, `%=`
- **Comparison operators**: `==`, `!=`, `>`, `<`, `>=`, `<=`
- **Logical operators**: `&&`, `||`, `!`

### 3. Expressions
- **Simple expressions**: variable references, literals
- **Arithmetic expressions**: mathematical calculations
- **Boolean expressions**: logical evaluations
- **Method call expressions**: function invocations
- **Array access expressions**: element retrieval

### 4. Statements
- **Declaration statements**: variable declarations
- **Assignment statements**: value assignments
- **Expression statements**: expressions with semicolons
- **Control flow statements**: if, switch, loops
- **Return statements**: method returns

### 5. Blocks
- **Simple blocks**: `{ }` grouping statements
- **Method blocks**: method body definitions
- **Control structure blocks**: if, loop, try-catch bodies
- **Variable scope** within blocks
- **Nested blocks** and scope hierarchy

### 6. Control Flow Statements
- **If-else statements**: conditional execution
  - Simple if
  - If-else
  - If-else-if ladder
  - Nested if statements
- **Switch statements**: multi-way branching
- **Loop statements**: repetitive execution
  - For loops
  - Enhanced for loops (for-each)
  - While loops
  - Do-while loops
- **Jump statements**: `break`, `continue`

### 7. Fields vs Variables
- **Instance fields**: object-specific data
- **Static fields**: class-shared data
- **Local variables**: method-scoped data
- **Parameters**: method input variables
- **Variable shadowing**: same names in different scopes

## Learning Objectives

After studying this code, you should understand:

1. How to declare and initialize different types of variables
2. How to use various operators to create expressions
3. The difference between statements and expressions
4. How code blocks define scope and group statements
5. How to implement conditional logic with if-else statements
6. When to use different types of loops
7. The difference between instance fields and local variables
8. Variable scope rules and shadowing

## How to Study This Code

1. **Start with `JavaFundamentalsMain.java`** - This provides an overview of basic concepts
2. **Study `VariablesAndOperators.java`** - Learn about data types and operators
3. **Review `ControlFlowStatements.java`** - Understand conditional and loop structures
4. **Examine `ExpressionsAndBlocks.java`** - Learn about expressions, statements, and blocks
5. **Analyze `FieldsVsVariables.java`** - Understand different variable types and scope

## Compilation and Execution

**Note**: This WebContainer environment cannot compile or run Java code as it lacks the Java Development Kit (JDK). However, you can:

1. **Study the code structure** and syntax
2. **Copy the files** to your local machine with Java installed
3. **Compile** using: `javac *.java`
4. **Run** using: `java JavaFundamentalsMain`

## Key Java Concepts Reference

### Variable Declaration Syntax
```java
// Format: [modifier] dataType variableName [= initialValue];
int number = 42;
String text = "Hello";
boolean flag = true;
```

### If-Else Syntax
```java
if (condition) {
    // statements
} else if (anotherCondition) {
    // statements
} else {
    // statements
}
```

### Loop Syntax
```java
// For loop
for (initialization; condition; update) {
    // statements
}

// While loop
while (condition) {
    // statements
}

// Enhanced for loop
for (dataType variable : collection) {
    // statements
}
```

### Block Structure
```java
{
    // This is a block
    // Variables declared here have block scope
    int localVar = 10;
}
// localVar is not accessible here
```

This project provides a comprehensive foundation for understanding Java's fundamental concepts and serves as a practical reference for basic Java programming.