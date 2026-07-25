package Section1;

// Take a character as input and determine whether it is a letter, digit, or special symbol.



public class CharacterCheck {
    public static void main(String[] args) {


                char  ch ='@';

                if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
                    System.out.println(ch + " is a letter.");
                } else if (ch >= '0' && ch <= '9') {
                    System.out.println(ch + " is a digit.");
                } else {
                    System.out.println(ch + " is a  symbol.");
                }
            }
        }
