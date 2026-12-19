package Referance_Variables;

public class Strings {

  public static void main(String[] args) {

    // String is a reference type in Java because String variables
    // hold references to String objects rather than storing the
    // actual string characters directly.

    // String literals are stored in the String Constant Pool (SCP).
    String s1 = "hello";

    // Java reuses the existing "hello" object from the String Constant Pool.
    // Therefore, s1 and s2 point to the same String object.
    String s2 = "hello";

    // 'new' explicitly creates a new String object in heap memory.
    // This object is separate from the one in the String Constant Pool.
    String s3 = new String("hello");

    // '==' compares object references (memory identity), not string content.
    // s1 and s3 refer to two different String objects, so it prints false.
    System.out.println(s1 == s3); // false

    // equals() compares the actual string content.
    // Both strings contain "hello", so it prints true.
    System.out.println(s1.equals(s3)); // true
  }
}