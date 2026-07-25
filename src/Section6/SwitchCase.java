package Section6;

// Use a switch-case to display the number of days in a given month.




public class SwitchCase {

        public static void main(String[] args) {
            int month = 2;

            switch (month) {
                case 1:
                    System.out.println("31");
                    break;
                case 2:
                    System.out.println("28 or 29");
                    break;
                case 3:
                    System.out.println("31");
                    break;
                case 4:
                    System.out.println("30");
                    break;
                case 5:
                    System.out.println("31");
                    break;
                case 6:
                    System.out.println("30");
                    break;
                case 7:
                    System.out.println("31");
                    break;
                case 8:
                    System.out.println("31");
                    break;
                case 9:
                    System.out.println("30");
                    break;
                case 10:
                    System.out.println("31");
                    break;
                case 11:
                    System.out.println("30");
                    break;
                case 12:
                    System.out.println("31");
                    break;
                default:
                    System.out.println("Invalid month");
            }
        }
    }


