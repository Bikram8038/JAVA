package IF_ELSE;

import java.util.Scanner;

public class importent {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
//        if (n%5==0 || n%3==0) {
//            if(n%15!=0){
//                System.out.println("Condition satisfied!");
//            }
//            else System.out.println("Not Satisfied for 15!");
//        }
//        else System.out.println("Not Satisfied");


        // ********************GIVE WRONG ANSWER*******************************
        if(n%5==0 || n%3==0 && n%15!=0){  // && operator priority higher than || , so FOR INPUT 30 => TRUE || (TRUE &&  FALSE)
            System.out.println("Condition satisfied!");                                        //  => TRUE || FALSE
        }                                                                                      //  => TRUE
        else System.out.println("Not Satisfied");

        // if((n%5==0 || n%3==0) && n%15!=0)  RIGHT FORMATE
    }
}
