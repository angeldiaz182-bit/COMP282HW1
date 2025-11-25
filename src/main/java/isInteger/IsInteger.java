package isInteger;
import java.util.Scanner;
public class IsInteger {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        IsInteger example = new IsInteger();
        System.out.print("Enter a string: ");
        String checker = scnr.nextLine();
        boolean result = example.isInt(checker);
        System.out.println(result);
    }
        public boolean isInt(String str){
            for (int i = 0; i < str.length(); i++) {
                if (!Character.isDigit(str.charAt(i))) {
                    return false;
                }
            }
            {
                return true;
            }
        }
    }

//    Given a string, determine if it is an integer. For example the
//    string “123” is an integer, but the string “hello” is not.
//
//    It is an integer if all of the characters in the string are digits.
//
//    Return true if it is an integer, or false if it is not.
//

