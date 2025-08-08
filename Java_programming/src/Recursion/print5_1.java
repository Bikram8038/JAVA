package Recursion;

import java.util.Scanner;

public class print5_1 {
    static void printNum(int n){
        if(n==0){
            return;
        }
        System.out.print(n+" ");
        printNum(n-1);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n=input.nextInt();
        printNum(n);
    }
}
