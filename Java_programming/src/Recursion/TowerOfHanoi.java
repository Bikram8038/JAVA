package Recursion;

import java.util.Scanner;

public class TowerOfHanoi {
    static void TOH(int n, String src,String helper, String dest,int i){
        if (n==1) {
            System.out.println("Transfer "+ src+" form "+dest);
            return;
        }
        TOH(n-1,src,dest,helper,i);
        System.out.println("Transfer "+ src+" form "+dest);
        TOH(n-1,helper,src,dest,i);
        System.out.print(" "+i);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter number of disk : ");
        int n= input.nextInt();
        int i=0;
        TOH(n,"S","H","D",i);
    }
}
