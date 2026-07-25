package Unit9;

import java.util.Hashtable;
import java.util.Enumeration;

    public class Lab3 {

        public static void main(String[] args) {

            Hashtable<Integer, String> ht = new Hashtable<>();

            ht.put(1, "Java");
            ht.put(2, "Python");
            ht.put(3, "C++");

            System.out.println("Hashtable elements: " + ht);


            Enumeration<Integer> keys = ht.keys();

            System.out.println("Keys in Hashtable:");
            while(keys.hasMoreElements()) {
                System.out.println(keys.nextElement());
            }
        }
    }

