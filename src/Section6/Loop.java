package Section6;

// Use a loop to print numbers from 1 to 100 but skip numbers divisible by 7.




public class Loop {

        public static void main(String[] args) {
            for (int i = 1; i <= 100; i++) {
                if (i % 7 != 0)
                    System.out.print(i + " ");
            }
        }
    }

