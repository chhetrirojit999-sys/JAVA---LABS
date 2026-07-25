package Unit8;

import java.io.FileWriter;
import java.util.Scanner;

public class Lab3 {

    public static void main(String[] args) {

        try {

            Scanner sc = new Scanner(System.in);
            FileWriter fw = new FileWriter("output.txt");

            System.out.println("Enter numbers (enter -1 to stop):");

            int num;

            while(true) {

                num = sc.nextInt();

                if(num == -1)
                    break;

                fw.write((num * num) + "\n");
            }

            fw.close();
            sc.close();

            System.out.println("Squares written to output.txt");

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}