// GP- 1,2,4,8,16,32
package LOOPS;
import java.util.Scanner;

public class GPnumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter number's of terms : ");
        int n = input.nextInt();
        int a = 1;
        for (int i = 1; i < n; i++) {
            System.out.println(a + " ");
            a = a*2;
        }
    }
}
