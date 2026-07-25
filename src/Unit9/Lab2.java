package Unit9;
import java.util.Vector;

    public class Lab2 {

        public static void main(String[] args) {

            Vector<String> v = new Vector<>();


            v.add("Java");
            v.add("Python");
            v.add("C++");

            System.out.println("Vector elements: " + v);


            v.remove("Python");
            System.out.println("After removing Python: " + v);


            System.out.println("Element at index 1: " + v.get(1));
        }
    }

