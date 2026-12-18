package Referance_Variables;

// An interface defines a contract that implementing classes must follow.
interface Person {
    public String profession();
}

// Engineer implements Person and provides its own implementation.
class Engineer implements Person {
    @Override
    public String profession() {
        return "Developper";
    }
}

// Doctor also implements Person and provides its own implementation.
class Doctor implements Person {
    @Override
    public String profession() {
        return "Surgeon";
    }
}

public class Interface {

    public static void main(String[] args) {

        // Person is an interface, but it can be used as a reference variable.
        // 'new Engineer()' creates an Engineer object in heap memory.
        // 'dev' stores the reference (address) of that Engineer object.
        // Although the reference type is Person, the actual object is Engineer.
        Person dev = new Engineer();

        // Similarly, 'doc' is a Person reference pointing to a Doctor object.
        Person doc = new Doctor();

        // Java executes the overridden method of the actual object (Engineer).
        System.out.println(dev.profession());
    }
}