package Codes;
import java.util.Scanner;
public class AreaOfaCycle {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("enter radius : ");
        double r=input.nextDouble();
        double circumference=2*3.14*r;
        double area= 3.14*r*r;
        System.out.println("radios is :" +circumference);
        System.out.println("circle are is : "+area);
    }
}
