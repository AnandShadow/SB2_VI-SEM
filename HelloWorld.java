/**
 * Sample Java Program - Hello World with additional features
 * This program demonstrates basic Java concepts
 */
public class HelloWorld {
    
    public static void main(String[] args) {
        // Print welcome message
        System.out.println("Hello, World!");
        System.out.println("Welcome to SB2_VI-SEM Repository");
        
        // Demonstrate basic operations
        int a = 10;
        int b = 20;
        int sum = add(a, b);
        System.out.println("Sum of " + a + " and " + b + " is: " + sum);
        
        // Print current date info
        System.out.println("Program executed successfully!");
    }
    
    /**
     * Method to add two numbers
     * @param x first number
     * @param y second number
     * @return sum of x and y
     */
    public static int add(int x, int y) {
        return x + y;
    }
}
