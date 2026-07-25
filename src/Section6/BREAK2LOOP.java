package Section6;

//Use break to stop a loop when the running total exceeds 500.


public class BREAK2LOOP {
    public static void main(String[] args) {
            int total = 200;
            int num = 100;

            while (true) {
                total += num;
                System.out.println("Total: " + total);

                if (total > 500) {
                    break;
                }

                num += 50;
            }

            System.out.println("Loop stopped because total > 500");
        }



}
