package Strings;

import java.util.Scanner;

public class String_reverse {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name : ");
        String st = input.nextLine();
        StringBuilder sd=new StringBuilder(st);
        for (int i = 0; i <sd.length()/2; i++) {
            int front=i;
            int back=st.length()-1-i;
            char frontChar= sd.charAt(front);
            char backChar= sd.charAt(back);

            sd.setCharAt(front,backChar);
            sd.setCharAt(back,frontChar);
        }
        System.out.println(sd);
    }
}
