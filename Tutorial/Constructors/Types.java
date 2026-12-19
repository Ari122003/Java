package Constructors;

class Car {

    int model;
    String color;

    // A constructor is a special member of a class used to initialize objects.
    // It has the same name as the class and does not have any return type,
    // not even void.

    // Parameterized Constructor:
    // A constructor that accepts parameters to initialize object properties
    // with values provided during object creation.
    public Car(int model, String color) {

        // 'this' refers to the current object whose constructor is executing.
        // this.model refers to the instance variable of the current object.
        // model refers to the local parameter passed to the constructor.
        this.model = model;
        this.color = color;
    }

    // No-Argument Constructor:
    // A constructor that does not accept any parameters.
    // It initializes object properties with predefined/default values.
    public Car() {
        this.model = 2020;
        this.color = "Red";
    }
}

public class Types {
    public static void main(String[] args) {

        // Calls the parameterized constructor.
        // Creates a Car object with model = 2024 and color = Black.
        Car car1 = new Car(2024, "Black");

        // Calls the no-argument constructor.
        // Creates a Car object with model = 2020 and color = Red.
        Car car2 = new Car();

    }
}