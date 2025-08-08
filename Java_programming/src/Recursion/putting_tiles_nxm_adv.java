// Q. Place tiles of size 1xm in a floor of size nxm.
package Recursion;
import java.util.Scanner;

public class putting_tiles_nxm_adv {
    static int count_ways(int n,int m){
        if(n==m){  //if n=m then only 2ways are possible
            return 2;
        }
        if(n<m){ // only 1 way possible
            return 1;
        }
        //vertically put tiles
        int horizontal=count_ways(n-m,m);
        //horizontally put tiles
        int vertical=count_ways(n-1,m);
        return horizontal+vertical;
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter numbers of row (n) : ");
        int n=input.nextInt();
        System.out.print("Enter numbers of column (m) : ");
        int m=input.nextInt();
        int ways=count_ways(n,m);
        System.out.print("Total ways : "+ways);
    }
}
