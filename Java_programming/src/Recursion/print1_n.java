package Recursion;

import java.util.Scanner;

public class print1_n {
    public static void printNum(int n){
        if(n<=0){
            return;
        }
        printNum(n-1);
        System.out.print(n+" ");
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n=input.nextInt();
        printNum(n);
    }
}
