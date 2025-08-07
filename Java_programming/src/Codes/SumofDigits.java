package Codes;

import java.util.Scanner;

public class SumofDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n=input.nextInt();
        int sum=0,m;
        while(n!=0){
            m=n%10;
            sum+=m;
            n/=10;
        }
        System.out.println("Sum of the digits is "+sum);
    }
}
