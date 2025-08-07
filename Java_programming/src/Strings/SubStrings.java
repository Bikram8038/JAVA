package Strings;

import java.util.Scanner;

public class SubStrings {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        String s=input.nextLine();
        System.out.println(s.substring(7));
        System.out.println(s.substring(0,6));
        System.out.println(s.substring(0,7));
        System.out.println(s);

        s=s+" new";
        System.out.println(s); //   s=new
        s=input.nextLine();
        System.out.println(s);
    }
}
