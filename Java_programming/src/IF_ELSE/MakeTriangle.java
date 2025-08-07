package IF_ELSE;

import java.util.Scanner;

public class MakeTriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 3 numbers : ");
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();
        if (a+b > c && a+c > b && b+c > a)  {
            System.out.println("Make Triangle");
        }
        else {
            System.out.println(" Don't make triangle");
        }

    }
}
