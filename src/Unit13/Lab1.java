package Unit13;

public class Lab1 {

        public static void main(String[] args) {
            String[][] table = {
                    {"1", "Rojit", "19"},
                    {"2", "Sujita", "18"},
                    {"3", "Raju", "20"}
            };


            System.out.println("ID\tName\tAge");
            System.out.println("--------------------");


            for (int i = 0; i < table.length; i++) {
                for (int j = 0; j < table[i].length; j++) {
                    System.out.print(table[i][j] + "\t");
                }
                System.out.println();
            }
        }
    }

