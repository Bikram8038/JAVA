package Strings;

import java.util.Scanner;

public class comperision {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Input two strings : ");
        String s1=input.nextLine();
        String s2=input.nextLine();
        if (s1.compareTo(s2)==0){
            System.out.println("same");
        }
        else System.out.println("not same");
    }
}
