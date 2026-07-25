package Section6;


//Use continue to print mumbers from 1-50 but skip multiples of 5.



public class CONTINUE {

        public static void main(String[] args) {
            for (int i = 1; i <= 50; i++) {
                if (i % 5 == 0) {
                    continue;
                }
                System.out.print(i + " ");
            }
        }
    }


