package IF_ELSE;

import java.util.Scanner;

public class leapYear {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a year : ");
        int n= input.nextInt();
        if(n%4==0 && n%100 !=0){
            System.out.println("LEAP YEAR ");
        } else if (n%400==0) {
            System.out.println("LEAP YEAR");
        }
        else {
            System.out.println(" Not LEAP YEAR");
        }
    }
}
