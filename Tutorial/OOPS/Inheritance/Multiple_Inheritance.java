package OOPS.Inheritance;

// Interface 1
interface Wave {

    // Abstract method: By default, public and abstract.
    void nature();
}

// Interface 2
interface Particle {

    // Abstract method: By default, public and abstract.
    void prop();
}

// Multiple Inheritance:
// Java does not support multiple inheritance through classes.
// However, a class can implement multiple interfaces.
// Light inherits the contracts of both Wave and Particle.
class Light implements Wave, Particle {

    // Providing implementation of the nature() method
    // declared inside the Wave interface.
    public void nature() {
        System.out.println("Light has wave nature");
    }

    // Providing implementation of the prop() method
    // declared inside the Particle interface.
    public void prop() {
        System.out.println("Light has wave prop");
    }
}

public class Multiple_Inheritance {

    public static void main(String[] args) {

        // Creating an object of Light class.
        Light l = new Light();

        // Polymorphism:
        // A parent interface reference can hold the object
        // of a class that implements that interface.

        Wave w = l;
        Particle p = l;

        // The same Light object is referenced using
        // two different interface reference types.

        w.nature(); // Calls Light's nature() implementation.
        p.prop(); // Calls Light's prop() implementation.
    }
}