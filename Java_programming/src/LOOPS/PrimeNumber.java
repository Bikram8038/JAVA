package LOOPS;

import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n=input.nextInt();
        boolean flag=true;
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                flag=false;
                break;
            }
        }
        if (flag==false) {
            System.out.println(n+" is composite number!");
        } else {
            System.out.println(n +" is Prime number!");
        }
    }
}
