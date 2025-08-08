package Recursion;

import java.util.Scanner;

public class Fibonacci {
    public static int  fibo(int n){
         if(n==1){
             return 0;
         }
         else if(n==2){
             return 1;
         }
         return fibo(n-1) + fibo(n-2);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n=input.nextInt();
        int rslt=fibo(n);
        System.out.print(n+"th fibonacci is : "+rslt);
    }
}
