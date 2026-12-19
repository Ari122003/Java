package Referance_Variables;

public class Array {
    public static void main(String[] args) {

        // An array is a reference type in Java because it is created
        // in heap memory, and the variable stores its reference.
        int[] arr = new int[5];

        // 'arr' is a reference variable that holds the reference
        // to the integer array object in heap memory.

        // Accessing the array elements using the reference variable.
        arr[0] = 5;

        // Uninitialized int array elements get the default value 0.
        // Therefore, arr[1] prints 0.
        System.out.println(arr[1]);
    }
}