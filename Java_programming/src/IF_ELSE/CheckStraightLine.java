package IF_ELSE;

import java.util.Scanner;

public class CheckStraightLine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter (x1 y1) : ");
        double x1 = input.nextInt();
        double y1 = input.nextInt();
        System.out.print("Enter (x2 y2) : ");
        double x2 = input.nextInt();
        double y2 = input.nextInt();
        System.out.print("Enter (x3 y3) : ");
        double x3 = input.nextInt();
        double y3 = input.nextInt();

        double m1=(y2-y1)/(x2-x1);
        double m2=(y3-y2)/(x3-x2);

        if (m1==m2){
            System.out.println(" They will make a straightLine");
        }
        else  System.out.println(" They will not make a straightLine");
    }
}
