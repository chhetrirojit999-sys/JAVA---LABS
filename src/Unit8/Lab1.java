package Unit8;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Lab1 {

    public static void main(String[] args) {

        try {

            FileOutputStream out = new FileOutputStream("file1.txt");
            out.write(65);
            out.close();

            FileInputStream in = new FileInputStream("file1.txt");
            int data = in.read();

            System.out.println("Data from file: " + (char)data);

            in.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}