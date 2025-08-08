package Recursion;

import java.util.Scanner;

public class invite_people_Adv {
    static int callGuest(int n){
        if(n<=1){  // if guest num is 1 and 0 , only one way.
            return 1;
        }
        // for single invite
        int way1=callGuest(n-1);
        //for pair invite
        int way2=(n-1)*callGuest(n-2);
        return way1+way2;
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the guest number : ");
        int n= input.nextInt();
        int numWays=callGuest(n);
        System.out.print("Total ways : "+numWays);
    }
}
