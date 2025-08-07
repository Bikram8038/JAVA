package Function;

import java.util.Scanner;

public class SumNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print(" Enter num1 : ");
        int n=input.nextInt();
        System.out.print(" Enter num2 : ");
        int m=input.nextInt();
        sum(n,m);
    }

    public static void sum(int a, int b) {
        System.out.println("Sum is : "+(a+b));
    }
}
