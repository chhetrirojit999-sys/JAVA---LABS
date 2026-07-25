package Unit10;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

    public class Lab1 {

        public static void main(String[] args) {


            List<String> list = new ArrayList<>();
            list.add("Java");
            list.add("Python");
            list.add("Java");
            System.out.println("List elements: " + list);


            Set<String> set = new HashSet<>();
            set.add("Java");
            set.add("Python");
            set.add("Java");
            System.out.println("Set elements: " + set);
        }
    }

