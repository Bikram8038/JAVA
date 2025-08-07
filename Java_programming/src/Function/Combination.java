package Function;

import java.util.Scanner;

public class Combination {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print(" Enter num1 : ");
        int n=input.nextInt();
        System.out.print(" Enter num2 : ");
        int m=input.nextInt();
        int x=fact(n)/(fact(m)*fact(n-m));
        System.out.println("Combination is : "+x);
    }
    public static int fact(int a) {
        if(a==1 || a==0) return 1;
        return a*fact(a-1);
    }
}
