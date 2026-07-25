package Section2;

//Convert a floating-point value to a string and back to a float.

public class floating2String {
    public static void main(String[] args) {


                float f = 12.34f;
                String str = String.valueOf(f);
                float f2 = Float.parseFloat(str);
                System.out.println("Float: " + f);
                System.out.println("String: " + str);
                System.out.println("Back to float: " + f2);
            }
        }

