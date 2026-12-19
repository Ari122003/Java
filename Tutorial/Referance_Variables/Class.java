package Referance_Variables;

// A class acts as a reference type in Java because its objects are stored
// in heap memory, and variables hold references (addresses) to those objects.
class Student {

}

public class Class {

    // 's' is a reference variable of type Student.
    // 'new Student()' creates an object in heap memory.
    // The variable 's' stores the reference to that object, not the object itself.
    Student s = new Student();
}