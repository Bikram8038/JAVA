package Recursion;

import java.util.Scanner;

public class permutation_Str {
    static void printPer(String str, String permutation){
        if(str.length()==0){
            System.out.println(permutation);
            return;
        }
        for (int i = 0; i <str.length() ; i++) {
            char currChar=str.charAt(i);
            String newstr=str.substring(0,i)+str.substring(i+1);  // abc = bc
            printPer(newstr,permutation+currChar);
        }
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a str : ");
        String str= input.next();
        printPer(str,"");
    }
}
