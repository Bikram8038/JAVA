// Display this AP- 4,7,10,13,16... upto 'n' terms .
// a=4 , d=3 , an= 4+(n-1)3= 3n+1
package LOOPS;
import java.util.Scanner;

public class NumSequence {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter number's of terms : ");
        int n=input.nextInt();
//        for(int i=4; i<=3*n+1 ; i=i+3){
//            System.out.println(i);
//        }
        int a=4,d=3;
        for(int i=0;i<n;i++){
            System.out.println(a+" ");
            a=a+d;
        }
    }
}
