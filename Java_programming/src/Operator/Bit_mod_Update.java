package Operator;

import java.util.Scanner;

public class Bit_mod_Update {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter Operation : ");
        int oper=input.nextInt(); // oper=1 set , oper=0 clear
        int n=5;
        int pos=1;
        int bitMask=1<<pos;
        if(oper==1){
            int newNum= bitMask | n;
            System.out.println(newNum);
        }
        else{
            int newBM=~(bitMask);
            int newNum=newBM & n;
            System.out.println(newNum);
        }
    }
}
