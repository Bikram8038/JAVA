package PRACTICES;

import java.util.Scanner;
import static java.lang.Math.sqrt;

public class findRoot {
    public static void root(int a,int b,int c){
        double D = b*b - 4*a*c;
        double r1;
        double r2;
        if(D>=0){

            r1=(-b+sqrt(D))/(2*a);
            r2=(-b-sqrt(D))/(2*a);
            System.out.println("Root 1= "+ r1);
            System.out.println("Root 2= "+ r2);
        }
        else{
            double ip= (double) -b /(2*a);
            double rp=sqrt(-D)/(2*a);
            System.out.println("Root1= "+(int)ip+" + i"+(int)rp);
            System.out.println("Root2= "+(int)ip+" - i"+(int)rp);
        }
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("aX^2 + bX + c = 0");
        System.out.print("Enter a ,b and c : ");
        int a=input.nextInt();
        int b= input.nextInt();
        int c= input.nextInt();
        root(a,b,c);
    }
}
