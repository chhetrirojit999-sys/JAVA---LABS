package Section4;

// Count how many elements in an array are even.

class evenNUmber {
    public static void main(String[] args) {
        int[] arr = {5, 10, 15, 20, 25};
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                count++;
            }
        }
        System.out.println("Number of even elements: " + count);
    }
}
