package Function;

import java.util.Scanner;

public class swapNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print(" Enter two number : ");
        int a= input.nextInt();
        int b= input.nextInt();
        swap(a,b);
    }

    public static void swap(int a, int b) {
        a=a-b;
        b=a+b;
        a=b-a;
        System.out.print("a= "+a+" , b= "+b);
    }
}
