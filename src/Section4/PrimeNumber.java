package Section4;


// Print only those array elements that are prime numbers.

public class PrimeNumber {
    public static void main(String[] args) {
            int arr[] = {2, 3, 4, 5, 6};

            for (int num : arr) {
                boolean prime = true;
                for (int j = 2; j < num; j++) {
                    if (num % j == 0) {
                        prime = false;
                        break;
                    }
                }
                if (prime && num > 1)
                    System.out.print(num + " ");
            }
        }
    }


