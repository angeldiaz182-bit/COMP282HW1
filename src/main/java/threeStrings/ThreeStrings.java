package threeStrings;
//Write a program that asks the user for three strings.
//
//Then, print out whether the first string
//concatenated to the second string is equal to the
//third string. Here are a few sample program runs:
//
//Sample Program 1:
//
//First string? pepper
//Second string? mint
//Third string? peppermint
//pepper + mint is equal to peppermint!
//Sample Program 2:
//
//First string? go
//Second string? fish
//Third string? donuts
//go + fish is not equal to donuts!
import java.util.Scanner;
public class ThreeStrings {

    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        System.out.println("Enter your first string:");
        String str1=scnr.nextLine();
        System.out.println("Enter your second string:");
        String str2=scnr.nextLine();
        System.out.println("Enter your third string:");
        String str3=scnr.nextLine();
        String temp = str1 + str2;
        if(temp.equals(str3)){
            System.out.println(str1 + " + " + str2 + " is equal to " + str3);
        }else{
            System.out.println(str1 + " + " + str2 + " is not equal to " + str3);
        }
    }
}
