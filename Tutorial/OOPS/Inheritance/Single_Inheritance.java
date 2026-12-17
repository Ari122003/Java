package OOPS.Inheritance;

/*
 * Parent Class / Superclass:
 *
 * Calculator is the parent class.
 * It contains common properties and methods that can be inherited
 * by its child classes.
 */
class Calculator {

    /*
     * Protected Variable:
     * The 'protected' access modifier allows access within the same
     * package and through inheritance in subclasses (subject to Java
     * protected access rules).
     */
    protected int x = 999;

    // Method defined in the parent class.
    void add(int a, int b) {
        System.out.println(a + b);
    }

    // Another method defined in the parent class.
    void subtract(int a, int b) {
        System.out.println(a - b);
    }
}

/*
 * Child Class / Subclass:
 *
 * AdvancedCalculator inherits the Calculator class using 'extends'.
 *
 * Single Inheritance:
 * When one child class inherits directly from one parent class,
 * it is called single inheritance.
 *
 * AdvancedCalculator automatically gets access to the accessible
 * properties and methods of Calculator.
 */
class AdvancedCalculator extends Calculator {

    // Method specific to the child class.
    void multiply(int a, int b) {
        System.out.println(a * b);
    }

    // Another method specific to the child class.
    void divide(int a, int b) {
        System.out.println((float) a / b);
    }
}

public class Single_Inheritance {

    public static void main(String[] args) {

        /*
         * Creating a Parent Class Object:
         *
         * This object can access the methods defined in Calculator.
         * It cannot directly access methods specific to AdvancedCalculator.
         */
        Calculator calc = new Calculator();

        calc.subtract(20, 5); // Output: 15

        /*
         * Creating a Child Class Object:
         *
         * AdvancedCalculator inherits from Calculator.
         * Therefore, its object can access:
         *
         * 1. Inherited members from Calculator.
         * 2. Its own members defined inside AdvancedCalculator.
         */
        AdvancedCalculator calc2 = new AdvancedCalculator();

        // Accessing the protected variable inherited from Calculator.
        System.out.println(calc2.x); // Output: 999

        // Calling the inherited method from the parent class.
        calc2.add(10, 20); // Output: 30

        // Calling the method defined in the child class.
        calc2.divide(10, 9); // Output: 1.1111112
    }
}