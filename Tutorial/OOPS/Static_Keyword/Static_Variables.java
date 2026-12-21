package OOPS.Static_Keyword;

class Student {

    // INSTANCE VARIABLES:
    // 1. These variables belong to individual objects, not the class.
    // 2. Every time a Student object is created, it gets its own copy
    // of these variables.
    // 3. Changes made to one object's instance variables do not affect
    // another object's instance variables.
    String name;
    int roll;

    // STATIC VARIABLE (CLASS VARIABLE):
    // 1. The 'static' keyword makes a variable belong to the class
    // rather than individual objects.
    // 2. Only ONE shared copy of this variable exists for the Student
    // class, regardless of how many Student objects are created.
    // 3. All Student objects share the same static variable.
    // 4. If one object changes the static variable, the change is
    // visible to all other objects.
    // 5. Static variables are initialized when the class is initialized.
    // 6. They can be accessed directly using the class name without
    // creating an object.
    //
    // Memory concept:
    // Instance variables -> Separate copies for every object.
    // Static variables -> One shared copy for the entire class.
    static String school = "BECMS";

    // CONSTRUCTOR:
    // Initializes the instance variables whenever a new Student object
    // is created.
    Student(String name, int roll) {

        // 'this' refers to the current object.
        // It distinguishes instance variables from constructor parameters.
        this.name = name;
        this.roll = roll;
    }

}

public class Static_Variables {

    // This is also a static variable.
    // It belongs to the Static_Variables class, not to its objects.
    static String hello = "hello";

    public static void main(String[] args) {

        // Creating two Student objects.
        // Each object gets its own name and roll variables.
        Student s1 = new Student("James", 22);
        Student s2 = new Student("John", 23);

        // Accessing a static variable directly.
        // This works because main() and hello both belong to the
        // Static_Variables class.
        System.out.println(hello);

        // Accessing instance variables through their respective objects.
        System.out.println(s1.name);
        System.out.println(s2.name);

        // ACCESSING STATIC VARIABLES:
        // Static variables should preferably be accessed using the class name.
        // This makes it clear that the variable belongs to the class.
        System.out.println(Student.school);

        // Changing the static variable using the class name.
        // Since school is shared, this change affects every Student object.
        Student.school = "TINT";

        // Both objects access the same updated static variable.
        System.out.println(s1.school);
        System.out.println(s2.school);

        // Static variables can technically be accessed through objects,
        // but this is discouraged because it may create confusion.
        System.out.println(Student.school);
    }
}