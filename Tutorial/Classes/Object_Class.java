
package Classes;

// Every Java class implicitly extends the Object class
// if it does not explicitly extend another class.

// Person indirectly inherits all the methods of Object.
class Person {

    String name = "Niladri";

}

public class Object_Class {

    public static void main(String[] args) {

        // Creating a Person object.
        // Object is the parent class of every Java class.
        // Therefore, a Person object can be stored in an Object reference.

        Object p = new Person();

        // getClass() is an instance method inherited from Object.
        // It returns the runtime class information of the object.
        // Here, the actual object belongs to the Person class.

        System.out.println(p.getClass());

        // getClass().getName() returns the fully qualified class name.
        System.out.println(p.getClass().getName());

        // toString() returns a string representation of the object.
        // The default implementation returns:
        // ClassName@HexadecimalHashCode
        System.out.println(p.toString());

        // hashCode() returns an integer hash code for the object.
        // It is commonly used by hash-based collections
        // such as HashMap and HashSet.
        System.out.println(p.hashCode());

        // equals() compares two object references.
        // The default implementation of equals() in Object
        // checks whether both references point to the same object.
        Object p2 = new Person();

        System.out.println(p.equals(p2)); // false

        // Both references point to the same object.
        Object p3 = p;

        System.out.println(p.equals(p3)); // true

    }
}
