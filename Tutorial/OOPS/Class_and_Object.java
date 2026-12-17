package OOPS;

/*
 * Class:
 * A class is a blueprint or template used to create objects.
 * It defines the properties (variables) and behaviors (methods)
 * that its objects will have.
 */
class Car {

    // Instance variable: Represents the property/state of a Car object.
    // Each Car object gets its own copy of this variable.
    int speed = 100;
}

public class Class_and_Object {

    public static void main(String[] args) {

        /*
         * Object Creation:
         * The 'new' keyword creates an object of the Car class in heap memory.
         *
         * 'Car' -> Reference type (class name).
         * 'car1' -> Reference variable that stores the object's reference.
         * 'new Car()' -> Creates a new Car object and initializes its instance
         * variables.
         */
        Car car1 = new Car();

        // Accessing the object's instance variable using the dot (.) operator.
        System.out.println("Speed of car1: " + car1.speed);

    }
}