
package Classes.Nested_Classes;

class OuterClass {

    // Static variable belongs to the OuterClass itself,
    // not to any particular object of OuterClass.
    static int staticVariable = 5;

    // Instance variable belongs to individual OuterClass objects.
    int instanceVariable = 10;

    // Static Nested Class:
    // A nested class declared using the static keyword.
    //
    // It is associated with the OuterClass itself,
    // rather than with an instance of OuterClass.
    //
    // Therefore, we can create its object without
    // creating an object of OuterClass first.

    public static class InnerClass {

        public void print() {

            // A static nested class can directly access
            // static members of the outer class.
            System.out.println("Static Variable: " + staticVariable);

            // A static nested class CANNOT directly access
            // instance members of the outer class.
            //
            // System.out.println(instanceVariable); // ERROR

            // Reason:
            // Instance variables belong to an OuterClass object,
            // but a static nested class does not automatically
            // have access to any OuterClass object.

        }

        // We can access instance members of the outer class
        // if we explicitly provide an OuterClass object.

        public void printInstanceVariable(OuterClass outerObj) {

            System.out.println(
                    "Instance Variable: " + outerObj.instanceVariable);

        }
    }
}

public class Static_Nested_Class {

    public static void main(String[] args) {

        // Creating an object of the static nested class.
        //
        // Syntax:
        // OuterClass.NestedClass object = new OuterClass.NestedClass();
        //
        // Notice that we do not need to create an OuterClass
        // object to instantiate its static nested class.

        OuterClass.InnerClass innerObj = new OuterClass.InnerClass();

        // Calling the method of the static nested class.
        innerObj.print();

        // Creating an OuterClass object separately
        // to demonstrate access to its instance variable.

        OuterClass outerObj = new OuterClass();

        // Passing the OuterClass object explicitly
        // allows the nested class to access its instance members.

        innerObj.printInstanceVariable(outerObj);

    }
}
