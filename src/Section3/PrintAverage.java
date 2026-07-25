package Section3;

// Accept a list of integers from command-line arguments, store them in an array, and print their average.


public class PrintAverage {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        double avg = (double) sum / numbers.length;
        System.out.println("Average: " + avg);
    }
}
