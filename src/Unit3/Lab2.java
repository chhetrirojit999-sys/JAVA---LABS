package Unit3;

public class Lab2 {


        int number;

        Lab2() {
            number = 10;
            System.out.println("Default Constructor Value: " + number);
        }


        Lab2(int n) {
            number = n;
            System.out.println("Parameterized Constructor Value: " + number);
        }

        public static void main(String[] args) {

            Lab2 obj1 = new Lab2();
            Lab2 obj2 = new Lab2(50);
        }
    }

