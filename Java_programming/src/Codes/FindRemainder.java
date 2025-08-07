package Codes;

import java.util.Scanner;

public class FindRemainder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter Dividend 'a' : ");
        int a=input.nextInt();
        System.out.print("enter divisor 'b' : ");
        int b= input.nextInt();
        // Dividend = Divisor * Quotient + remainder
        // remainder = Dividend - Divisor * Quotient
        int c = a/b;     // Quotient (vag_fal)
        int Remainder= a - b*c;
        int R2=a%b;
        System.out.println("Remainder is : "+Remainder);
        System.out.println("Remainder using % is : "+R2);
    }
}
