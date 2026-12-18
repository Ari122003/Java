package OOPS.Polymorphism;

// An anonymous class is a class without a name.
// It is generally used when we need to override a method
// for a one-time implementation.

class My {

    public void func() {
        System.out.println("My function");
    }
}

// Abstract class containing an abstract method.
// Any concrete child class must provide its implementation.
abstract class Ship {

    public abstract void move();
}

public class Annonymous_Overriding {

    public static void main(String[] args) {

        // Anonymous Class with Method Overriding:
        // Creating an anonymous child class of My.
        // It overrides the existing func() method.
        // No separate named child class is required.

        My m = new My() {

            @Override
            public void func() {
                System.out.println("My function is overridden");
            }
        };

        // Calls the overridden func() method of the anonymous class.
        // Runtime polymorphism: JVM executes the implementation
        // based on the actual object created.
        m.func();

        // Anonymous Class with an Abstract Class:
        // Ship is an abstract class, so we cannot create its direct object.
        // Instead, we create an anonymous child class of Ship.
        // The anonymous class provides the implementation of move().

        Ship ship = new Ship() {

            @Override
            public void move() {
                System.out.println("Ship is moving........");
            }
        };

        // Calls the move() implementation provided by the anonymous class.
        ship.move();
    }
}