package OOPS;

/*
 * Constructor:
 * A constructor is a special member of a class that is automatically
 * called when an object is created.
 *
 * Purpose:
 * - Initialize instance variables.
 * - Set the initial state of an object.
 *
 * Rules:
 * - Constructor name must be the same as the class name.
 * - A constructor does not have a return type, not even void.
 * - It is invoked automatically when an object is created using 'new'.
 */

class Car {

    int speed;

    /*
     * No-Argument Constructor:
     * A constructor that does not accept any parameters.
     *
     * It initializes the speed variable to 200 whenever
     * a new Car object is created.
     */
    public Car() {
        speed = 200;
    }
}

class Bike {

    int speed;

    /*
     * Parameterized Constructor:
     * A constructor that accepts parameters to initialize
     * an object's instance variables.
     *
     * 'this.speed' refers to the instance variable of the current object.
     * 'speed' refers to the constructor parameter.
     */
    public Bike(int speed) {

        this.speed = speed;
    }
}

public class Constructor {

    public static void main(String[] args) {

        /*
         * Object Creation:
         * The Car() constructor is automatically invoked.
         * It initializes car.speed to 200.
         */
        Car car = new Car();

        /*
         * Object Creation:
         * The Bike(int speed) constructor is automatically invoked.
         * The argument 100 is passed to the constructor.
         * It initializes bike.speed to 100.
         */
        Bike bike = new Bike(100);

        // Accessing the initialized instance variables.
        System.out.println(car.speed); // Output: 200
        System.out.println(bike.speed); // Output: 100

    }
}