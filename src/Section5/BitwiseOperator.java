package Section5;


//20. Demonstrate bitwise operations (AND, OR, XOR, shift) on two integers.



public class BitwiseOperator {
    public static void main(String[] args) {
        int a = 5;
        int b = 3;

        System.out.println("a & b = " + (a & b));
        System.out.println("a | b = " + (a | b));
        System.out.println("a ^ b = " + (a ^ b));
        System.out.println("a << 1 = " + (a << 1));
        System.out.println("a >> 1 = " + (a >> 1));
    }
}
