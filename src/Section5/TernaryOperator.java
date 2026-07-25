package Section5;

//21. Use a ternary operator to find the largest of three numbers.


public class TernaryOperator {
    public static void main(String[] args) {
            int a = 10, b = 20, c = 15;
            int largest;

            if (a > b && a > c) {
                largest = a;
            } else if (b > c) {
                largest = b;
            } else {
                largest = c;
            }

            System.out.println("Largest number is: " + largest);
        }
    }


