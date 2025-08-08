package Recursion;

import java.util.Scanner;

public class Factorial {
    public static int fact(int n){
        if(n==0 || n==1){
            System.out.println(1);
            return 1;
        }
        System.out.print(n+"*");
        return n * fact(n-1);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("enter a number : ");
        int n=input.nextInt();
        int rslt=fact(n);
        System.out.println("Factorial is : "+rslt);
    }
}
