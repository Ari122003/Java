package OOPS.Static_Keyword;

class SB {

    static int x;

    static {
        x = 100;

        System.out.println("Static block");
    }

    SB() {
        System.out.println("Constructor");
    }

}

public class Static_blocks {
    public static void main(String[] args) throws ClassNotFoundException {

        Class.forName("OOPS.Static_Keyword.SB");

    }
}
