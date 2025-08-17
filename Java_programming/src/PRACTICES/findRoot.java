package PRACTICES;

import java.util.Scanner;

public class findRoot {
    public static void root(int A,int B){
        B=-(B+1);
        float X= (float)B / (float)A;
        System.out.print("Root is :"+ X);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("aX^2 + bX + X = 0");
        System.out.print("Enter a and b : ");
        int a=input.nextInt();
        int b= input.nextInt();
        root(a,b);
    }
}
