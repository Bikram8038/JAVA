// ******************************String is Immutable (can't delete or change)**************************

package Strings;

import java.util.Scanner;

public class String1 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("enter : ");
        String s1=input.nextLine();
        System.out.println("String is : " +s1);
        // length
        System.out.println("length : "+s1.length());
        // all char
        for (int i = 0; i < s1.length(); i++) {
            System.out.print(" "+s1.charAt(i));
        }
    }
}