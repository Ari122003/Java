package Methods;

class Car {

    // A static method belongs to the class rather than individual objects.
    // It can be called directly using the class name without creating an object.
    public static void horn() {
        System.out.print("Piiiiiiiiiiii");
    }
}

public class Static_Methods {
    public static void main(String[] args) {

        // Calling the static method using the class name.
        // No Car object needs to be created because horn() is static.
        Car.horn();

    }
}