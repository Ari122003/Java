package Classes;

/*
 * Abstract Class:
 *
 * An abstract class is a class that cannot be instantiated directly.
 *
 * It is used as a blueprint for other classes that inherit from it.
 *
 * An abstract class can contain:
 * 1. Instance variables
 * 2. Constructors
 * 3. Concrete methods (methods with a body)
 * 4. Abstract methods (methods without a body)
 * 5. Static methods and blocks
 *
 * An abstract class is declared using the 'abstract' keyword.
 */

// Abstract parent class
abstract class Vehicle {

    // Instance variable shared by all child classes.
    int number;

    // Concrete method:
    // An abstract class can have normal methods with implementations.
    // Child classes inherit this method and can use it directly.
    void display() {
        System.out.println("Vehicle Number: " + number);
    }

    /*
     * Constructor in an abstract class:
     *
     * An abstract class can have a constructor even though
     * we cannot create its object directly.
     *
     * This constructor is executed when an object of a child
     * class is created.
     *
     * The child class uses super() to invoke this constructor
     * and initialize the inherited instance variables.
     */
    Vehicle(int number) {
        this.number = number;
    }

    /*
     * Abstract Method:
     *
     * An abstract method is declared without a method body.
     *
     * It defines WHAT a child class must do, but not HOW
     * the child class should perform that operation.
     *
     * Every concrete (non-abstract) child class must provide
     * an implementation of this method.
     *
     * Abstract methods can only be declared inside an
     * abstract class or an interface.
     */
    abstract void start();
}

/*
 * Bike is a concrete child class of Vehicle.
 *
 * It inherits:
 * 1. The instance variable 'number'.
 * 2. The concrete method 'display()'.
 * 3. The abstract method requirement 'start()'.
 *
 * Since Bike is not abstract, it MUST implement all inherited
 * abstract methods.
 */
class Bike extends Vehicle {

    String model;

    Bike(int number, String model) {

        /*
         * super() calls the constructor of the parent class.
         *
         * It initializes the inherited 'number' variable
         * by passing the value to the Vehicle constructor.
         *
         * The parent constructor executes before the child
         * class constructor body.
         */
        super(number);

        this.model = model;
    }

    /*
     * Method Overriding:
     *
     * The parent class declares start() as an abstract method
     * without providing its implementation.
     *
     * The Bike class provides its own implementation.
     *
     * @Override indicates that this method overrides a method
     * declared in the parent class.
     */
    @Override
    void start() {
        System.out.println("Bike " + model + " is starting.");
    }
}

public class Abstract_Class {

    public static void main(String[] args) {

        /*
         * We cannot create an object of Vehicle because it is
         * an abstract class.
         *
         * Vehicle v = new Vehicle(1234); // Compilation Error
         *
         * However, we can create an object of Bike because
         * Bike is a concrete class that implements start().
         */
        Bike bike = new Bike(1234, "Yamaha");

        // Inherited concrete method from the Vehicle class.
        bike.display();

        // Implemented abstract method from the Vehicle class.
        bike.start();
    }
}