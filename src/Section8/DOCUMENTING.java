package Section8;

// Document a method using JavaDoc comments explaining parameters and return types.


public class DOCUMENTING {
    /**
         * Adds two numbers.
         * @param a first number
         * @param b second number
         * @return sum of a and b
         */
        static int add(int a, int b) {

            return a + b;
        }
        public static void main(String[] args) {
            System.out.println(add(5, 10));
        }
    }


