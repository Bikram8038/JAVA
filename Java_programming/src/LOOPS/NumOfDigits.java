package LOOPS;

import java.util.Scanner;

public class NumOfDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n= input.nextInt();
        int f=0;
        if(n==0){
            f++;
        }
        else{
            while(n!=0){
                n=n/10;
                f++;
            }
        }
        System.out.println("Number of digits : "+f);
    }
}
