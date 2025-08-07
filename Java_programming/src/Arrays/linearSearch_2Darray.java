package Arrays;
import java.util.Scanner;

public class linearSearch_2Darray {
    public static int[] findElement(int[][] arr,int x,int n,int m){
        int[] reslt=new int[2];
        for (int i = 0; i <n ; i++) {
            for (int j = 0; j < m; j++) {
                if(x==arr[i][j]){
                    reslt[0]=i;
                    reslt[1]=j;
                    return reslt;
                }
            }
        }
        return reslt;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print(" Enter row & columns : ");
        int n=input.nextInt();
        int m=input.nextInt();
        int[][] arr=new int[n][m];
        System.out.println("Enter elements : ");
        for (int i = 0; i <n ; i++) {
            for (int j = 0; j <m ; j++) {
                arr[i][j]=input.nextInt();
            }
        }
        System.out.print("Enter find elements : ");
        int x=input.nextInt();
        int[] res = findElement(arr,x,n,m);
        System.out.print(" index : ( "+res[0]+", "+res[1]+" )");
    }
}
