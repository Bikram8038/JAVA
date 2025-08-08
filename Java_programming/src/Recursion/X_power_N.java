package Recursion;

import java.util.Scanner;

public class X_power_N {
    static int powerfun(int x, int n){  // *************** time complexity is O(n)
        if(n==0){
            return 1;
        }
        return x*powerfun(x,n-1);
    }
    // method two
    static int powerfun2(int x,int n){   //***************** time complexity is O(log n)
        if(x==0)
            return 0;
        if(n==0)
            return 1;
        if(n%2==0)
            return powerfun2(x,n/2)*powerfun2(x,n/2);
        else
            return powerfun2(x,n/2)*powerfun2(x,n/2)*x;
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number(base) : ");
        int x= input.nextInt();
        System.out.print("Enter exponent: ");
        int n= input.nextInt();
        if(x==0){
            System.out.println("Result is : 0");
        }
        else {
            int num = powerfun(x, n);
            System.out.println("Result is : " + num);
        }
        // second method
        int result2=powerfun2(x,n);
        System.out.println("result :"+result2);
    }
}
