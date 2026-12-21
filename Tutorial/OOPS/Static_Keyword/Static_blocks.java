package OOPS.Static_Keyword;

class SB {

    // Static variables belong to the class rather than individual objects.
    // They are initialized only once when the class is loaded.
    static int x;

    // STATIC BLOCK:
    // 1. A static block is a block of code declared using the 'static' keyword.
    // 2. It executes automatically when the JVM initializes the class.
    // 3. It executes only ONCE per class loader, regardless of how many objects
    // are created.
    // 4. It is mainly used to perform complex initialization of static variables.
    // 5. Static blocks execute before constructors and before the class is
    // used to create its first object.
    static {

        // Assigning a value to the static variable.
        // This initialization happens automatically during class initialization.
        x = 100;

        System.out.println("Static block");
    }

    // CONSTRUCTOR:
    // A constructor executes whenever a new object of this class is created.
    // Unlike a static block, a constructor executes once for every object.
    SB() {
        System.out.println("Constructor");
    }

}

public class Static_blocks {

    public static void main(String[] args) throws ClassNotFoundException {

        // Class.forName() loads the specified class and initializes it.
        //
        // During initialization:
        // 1. Static variables receive their default values.
        // 2. Static variable initializers and static blocks execute
        // in their order of appearance.
        //
        // Therefore, the static block of SB executes here.
        //
        // IMPORTANT:
        // Class.forName() does NOT create an object.
        // Therefore, the constructor is NOT executed.

        Class.forName("OOPS.Static_Keyword.SB");

    }
}
