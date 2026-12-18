package OOPS.Polymorphism;

class Calculator {

    // Method Overloading:
    // Same method name (sum), but different parameter types.
    int sum(int a, int b) {
        return a + b;
    }

    // Same method name, but accepts double parameters instead of int.
    // The compiler distinguishes this method based on parameter types.
    double sum(double a, double b) {
        return a + b;
    }

    // Same method name, but accepts a variable number of int arguments.
    // Varargs (...) allows us to pass any number of integer arguments.
    int sum(int... a) {

        int total = 0;

        for (int i : a) {
            total += i;
        }

        return total;
    }

}

public class Method_Overloading {

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        // Calls sum(int, int) because both arguments are integers.
        System.out.println(calc.sum(5, 7));

        // Calls sum(double, double) because both arguments are doubles.
        System.out.println(calc.sum(5.2, 7.1));

        // Calls sum(int...) because we are passing four integer arguments.
        System.out.println(calc.sum(5, 7, 9, 11));

    }
}