
package Classes.Nested_Classes;

class OuterClass {

    // Instance variable:
    // Belongs to an individual OuterClass object.
    int instanceVariable = 10;

    // Static variable:
    // Belongs to the OuterClass itself and is shared
    // among all OuterClass objects.
    static int staticVariable = 20;

    // NON-STATIC INNER CLASS:
    //
    // A class declared inside another class without
    // using the static keyword is called a non-static inner class.
    //
    // Every object of this inner class is associated
    // with a particular object of the outer class.
    //
    // Therefore, we cannot create its object independently
    // without first creating an OuterClass object.

    class InnerClass {

        public void innerMethod() {

            // A non-static inner class can directly access
            // instance variables of the outer class.
            //
            // It can do this because it is associated
            // with an OuterClass object.

            System.out.println(
                    "Instance Variable: " + instanceVariable);

            // It can also directly access static variables
            // of the outer class.

            System.out.println(
                    "Static Variable: " + staticVariable);

            // Both variables can be accessed directly
            // without creating another OuterClass object.

            System.out.println(
                    "Sum: " + (instanceVariable + staticVariable));
        }
    }
}

public class Non_Static_Nested_Class {

    public static void main(String[] args) {

        // STEP 1: Create an object of the outer class.
        //
        // This is necessary because a non-static inner class
        // requires an associated OuterClass object.

        OuterClass outerObj = new OuterClass();

        // STEP 2: Create an object of the inner class.
        //
        // Syntax:
        // OuterClass.InnerClass obj = outerObject.new InnerClass();
        //
        // Notice the use of:
        // outerObj.new InnerClass()
        //
        // This associates the inner class object with outerObj.

        OuterClass.InnerClass innerObj = outerObj.new InnerClass();

        // STEP 3: Call the inner class method.

        innerObj.innerMethod();

    }
}
