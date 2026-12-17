package OOPS;

/*
 * Method:
 * A method is a block of code that performs a specific task.
 *
 * Methods help achieve code reusability, modularity, and maintainability.
 *
 * A method can accept parameters, perform operations, and return a value.
 */

class Adder {

    /*
     * Instance Method:
     * - Defined inside a class.
     * - Belongs to an object of the class.
     * - Can be called using an object reference.
     *
     * int -> Return type of the method.
     * add -> Method name.
     * (int a, int b) -> Parameters passed to the method.
     */
    int add(int a, int b) {
        return a + b;
    }
}

public class Methods {

    // Instance method defined inside the Methods class.
    int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        /*
         * Creating an object of the Methods class.
         * Since add() is an instance method, we need an object
         * to call it.
         */
        Methods m = new Methods();

        // Calling the add() method using the object reference.
        // 5 and 2 are arguments passed to the method.
        System.out.println(m.add(5, 2)); // Output: 7

        /*
         * Creating an object of the Adder class.
         * A method can be defined in one class and called
         * from another class using its object.
         */
        Adder ad = new Adder();

        // Calling the add() method of the Adder class.
        System.out.println(ad.add(4, 8)); // Output: 12
    }
}