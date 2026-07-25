package Unit3;

public class Lab4 {


        int add(int a, int b) {
            return a + b;
        }

        int add(int a, int b, int c) {
            return a + b + c;
        }

        public static void main(String[] args) {

            Lab4 obj = new Lab4();

            System.out.println("Sum of two numbers: " + obj.add(10,20));
            System.out.println("Sum of three numbers: " + obj.add(10,20,30));
        }
    }

