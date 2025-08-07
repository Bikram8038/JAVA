package Function;

import java.util.Scanner;

public class GreatestNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a  : ");
        int a =input.nextInt();
        System.out.print("Enter b  : ");
        int b =input.nextInt();
        System.out.print("Enter c  : ");
        int c =input.nextInt();
        System.out.println(Math.max(a,Math.max(b,c)));
    }
}
