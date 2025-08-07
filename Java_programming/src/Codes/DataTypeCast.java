package Codes;

import java.util.Scanner;

public class DataTypeCast {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        char ch=input.next().charAt(0);
        int b = (int)ch;
        System.out.println(b);
    }
}
