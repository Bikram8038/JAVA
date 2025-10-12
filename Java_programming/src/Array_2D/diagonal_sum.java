package Array_2D;

public class diagonal_sum {
    public static int diagonalSum(int[][] arr){
        int i=0;
        int n= arr.length-1;
        int sum1=0;
        while (i<=n){
            sum1+=arr[i][i];
            if(i!=n-i){
                sum1+=arr[i][n-i];
            }
            i++;
        }
        return sum1;
    }
    public static void main(String[] args) {
        int[][] matrix={
                { 1, 2, 3},
                { 5, 6, 7},
                { 9,10,11}
        };
        int sum=diagonalSum(matrix);
        System.out.println(sum);
    }
}
