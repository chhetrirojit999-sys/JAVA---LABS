package Section4;


// Create a boolean array of size 5 and toggle (flip) its values.

public class BooleanArray {
    public static void main(String[] args) {
            boolean arr[] = {true,false,true,false,true};

            for(int i=0;i<arr.length;i++){
                arr[i] = !arr[i];
            }

            for(int i=0;i<arr.length;i++){
                System.out.print(arr[i]+" ");
            }
        }
    }

