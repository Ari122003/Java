package OOPS.Abstraction;

/*
 * Abstraction:
 * Abstraction is an OOP concept that hides implementation details
 * and exposes only the essential functionality to the user.
 *
 * In Java, abstraction can be achieved using:
 * 1. Abstract Classes
 * 2. Interfaces
 *
 * An abstract class can contain:
 * - Abstract methods (methods without a body).
 * - Concrete methods (methods with a body).
 * - Instance variables and constructors.
 */

abstract class Car {

    /*
     * Abstract Method:
     * - A method declared using the 'abstract' keyword.
     * - Does not have a method body.
     * - Its implementation must be provided by a concrete subclass.
     *
     * It defines WHAT a Car should do, not HOW it should do it.
     */
    abstract void run();

}

class Sedan extends Car {

    /*
     * Method Overriding:
     * The Sedan class provides its own implementation of
     * the abstract run() method inherited from the Car class.
     *
     * It defines HOW a Sedan runs.
     */
    @Override
    void run() {
        System.out.println("Sedan is running");
    }
}

public class Abstract_Class {

    public static void main(String[] args) {

        /*
         * Runtime Polymorphism:
         *
         * Car -> Parent class reference.
         * Sedan -> Child class object.
         *
         * An abstract class cannot be instantiated directly,
         * but its reference can point to an object of its subclass.
         *
         * The overridden run() method of Sedan is executed at runtime.
         */
        Car car = new Sedan();

        // Calling the overridden method using the parent class reference.
        car.run(); // Output: Sedan is running

    }
}