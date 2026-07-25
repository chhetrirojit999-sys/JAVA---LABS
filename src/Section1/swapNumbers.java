package Section1;

//Write a program to swap two numbers using a temporary variable and without using a temporary variable.

public class swapNumbers {
    public static void main(String args[]) {

        int a = 5;
        int b = 10;


        int temp = a;
        a = b;
        b = temp;
        System.out.println("After swapping (with temp): a = " + a + ", b = " + b);
    }
    }
