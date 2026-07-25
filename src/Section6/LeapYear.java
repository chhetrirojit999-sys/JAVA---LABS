package Section6;

// Write a program to check if a given year is a leap year.




public class LeapYear {
    public static void main(String[] args){
            int year = 2024;
            if(year%4==0 && (year%100!=0 || year%400==0)){
                System.out.println("Leap year");
            }else{
                System.out.println("Not leap year");
            }
        }
    }


