package Unit10;

import java.util.HashSet;
import java.util.TreeSet;

    public class Lab2{

        public static void main(String[] args) {


            HashSet<String> hs = new HashSet<>();
            hs.add("Java");
            hs.add("Python");
            hs.add("C++");
            hs.add("Java");
            System.out.println("HashSet elements: " + hs);


            TreeSet<String> ts = new TreeSet<>();
            ts.add("Java");
            ts.add("Python");
            ts.add("C++");
            ts.add("Java");
            System.out.println("TreeSet elements (sorted): " + ts);
        }
    }

