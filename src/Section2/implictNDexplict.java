package Section2;


// Demonstrate implicit and explicit type conversion between all numeric types.

public class implictNDexplict {
    public static void main(String[] args) {


        int i = 10;
        float f = i;
        System.out.println("Implict conversion: " + f);


        double d = 9.78;
        int x = (int) d;
        System.out.println("Explict conversion: " + x);
    }
}

