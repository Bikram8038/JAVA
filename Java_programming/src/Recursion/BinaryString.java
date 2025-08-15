//Print all binary string of N size without consecutive ones( 11 not allow )
package Recursion;
import java.util.Scanner;
import static java.lang.Math.pow;

public class BinaryString {
    public static void printStr(int n,String str, String last){
        if (str.length()==n) {
            System.out.println(str);
            return;
        }
        printStr(n, str + "0", "0");
        if(last=="0"){
            printStr(n,str+"1","1");
        }
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter number 0f bits :");
        int n= input.nextInt();
        printStr(n,"","0");
    }
}
