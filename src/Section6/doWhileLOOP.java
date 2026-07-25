package Section6;

// Write a do-while loop to repeatedly ask the user for input until they enter 0.




public class doWhileLOOP {

        public static void main(String[] args) {
            int[] inputs = {3, 5, 7, 0};
            int i = 0;
            int num;

            do {
                num = inputs[i];
                System.out.println("You entered: " + num);
                i++;
            } while (num != 0);

            System.out.println("Program stopped because 0 was entered.");
        }
    }

