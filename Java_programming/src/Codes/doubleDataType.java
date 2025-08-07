package Codes;

import java.util.Scanner;

public class doubleDataType {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first var : ");
        double a = input.nextDouble();
        System.out.print("Enter second var : ");
        double b=input.nextDouble();
        double div= a/b;
        System.out.print("Division is : "+div);
    }
}
