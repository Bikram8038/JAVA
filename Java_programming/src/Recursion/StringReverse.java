package Recursion;

import java.util.Scanner;

public class StringReverse {
    static void reverse(String str, int len){
        if(len<0){
            return;
        }
        System.out.print(str.charAt(len));
        reverse(str,len-1);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a string : ");
        String str=input.nextLine();
        System.out.print("Reverse string : ");
        reverse(str,str.length()-1);
    }
}
