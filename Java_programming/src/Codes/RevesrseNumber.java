package Codes;

import java.util.Scanner;

public class RevesrseNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n= input.nextInt();
        int Num=0,m;
        while(n!=0){
            m=n%10;
            Num=Num*10+m;
            n/=10;
        }
        System.out.println("Reverse is : "+ Num);
    }
}
