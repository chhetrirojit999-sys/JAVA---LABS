package Unit8;

import java.io.FileReader;
import java.io.FileWriter;

public class Lab2 {

    public static void main(String[] args) {

        try {

            FileWriter fw = new FileWriter("text.txt");
            fw.write("Hello Java");
            fw.close();

            FileReader fr = new FileReader("text.txt");
            int i;

            while((i = fr.read()) != -1) {
                System.out.print((char)i);
            }

            fr.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}