package Array_2D;

public class MatrixSearch {
    public static boolean spiralSrearch(int[][] arr,int key){
        int n=arr.length;
        int i=0;
        int j=n-1;
        while (i<n && j>=0){
            if(arr[i][j]==key){
                System.out.println("Element found at ("+i+","+j+")");
                return true;
            }
            else if (arr[i][j]>key) {
                j--;
            }
            else
                i++;
        }
        System.out.println("Not found");
        return false;
    }
    public static void main(String[] args) {
        int[][] matrix={
                {1 ,2 ,3 ,4 },
                {5 ,6 ,7 ,8 },
                {9 ,10,11,12},
                {13,14,15,16}
        };
        spiralSrearch(matrix,15);
    }
}
