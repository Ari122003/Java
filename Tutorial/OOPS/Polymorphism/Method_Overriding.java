package OOPS.Polymorphism;

// Parent class
class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Child class 1
class Dog extends Animal {

    // Method Overriding:
    // Dog provides its own implementation of the parent's sound() method.
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

// Child class 2
class Cat extends Animal {

    // Method Overriding:
    // Cat provides its own implementation of the parent's sound() method.
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class Method_Overriding {

    public static void main(String[] args) {

        // Parent class reference holding a child class object.
        Animal a;

        // Parent reference points to Dog object.
        a = new Dog();

        // JVM calls Dog's overridden sound() method at runtime.
        a.sound(); // Dog barks

        // The same parent reference now points to Cat object.
        a = new Cat();

        // JVM calls Cat's overridden sound() method at runtime.
        a.sound(); // Cat meows

    }
}
