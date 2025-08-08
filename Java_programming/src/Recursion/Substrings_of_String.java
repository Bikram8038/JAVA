package Recursion;

import java.util.Scanner;

public class Substrings_of_String {
    static void subStrings(String str, int idx, String newstr){
        if(idx==str.length()){
            System.out.println(newstr);
            return;
        }
        // to
        char currChar=str.charAt(idx);
        subStrings(str,idx+1,newstr+currChar);
        subStrings(str,idx+1,newstr);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a string : ");
        String str= input.nextLine();
        subStrings(str,0,"");
    }
}
