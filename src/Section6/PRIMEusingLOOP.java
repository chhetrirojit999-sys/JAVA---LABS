package Section6;

// Write a program to check whether a number is prime using a for loop.


public class PRIMEusingLOOP {

        public static void main(String[] args){
            int num=28;
            boolean prime=true;
            for(int i=2;i<num;i++){
                if(num%i==0){
                    prime=false;
                }
            }
            System.out.println(prime?"Prime":"Not Prime");
        }
    }

