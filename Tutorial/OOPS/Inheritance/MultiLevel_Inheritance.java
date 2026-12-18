package OOPS.Inheritance;

// Child class inherits AdvancedCalculator
// It gets access to the accessible methods of AdvancedCalculator.
// It can also access inherited methods of Calculator.
class SuperCalculator extends AdvancedCalculator {

    void power(double a, double b) {
        System.out.println(Math.pow(a, b));
    }
}

public class MultiLevel_Inheritance {

    public static void main(String[] args) {

        // Creating an object of the last derived class.
        SuperCalculator sc = new SuperCalculator();

        // Accessing its own method.
        sc.power(5, 6);

        // Accessing methods inherited from AdvancedCalculator.
        sc.multiply(5, 6);
        sc.divide(10, 2);

        // Accessing methods inherited indirectly from Calculator.
        sc.add(10, 20);
        sc.subtract(20, 10);
    }
}
