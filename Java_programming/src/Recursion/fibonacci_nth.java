package Recursion;

import java.util.Scanner;

public class fibonacci_nth {
    public static void fibo(int n,int i,int j){
        if(n==0){
            return;
        }
        int c=i+j;
        System.out.print(" "+c);
        fibo(n-1,j,c);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n=input.nextInt();
        int i=0,j=1;
        System.out.print(i);
        System.out.print(" "+j);
        fibo(n-2,i,j);

    }
}
