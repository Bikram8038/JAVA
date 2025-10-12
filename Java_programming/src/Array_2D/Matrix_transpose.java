package Array_2D;

public class Matrix_transpose {
    public static void transpose(int[][] arr){
        int i=0;
        int n=arr.length-1; // 1

        int m=arr[0].length-1; // 3
        int[][] newMat=new int[m+1][n+1];
        while (i<=n){ //0-1
            int j=0;
            while (j<=m){ // 0-3
                newMat[j][i] = arr[i][j];
                j++;
            }
            i++;
        }
        System.out.println("Transpose matrix : ");
        print(newMat);
    }
    public static void main(String[] args) {
        int[][] matrix={{1,2,3,4},
                        {5,6,7,8}
        };
        print(matrix);
        transpose(matrix);
    }
    public static void print(int[][] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(" "+arr[i][j]);
            }
            System.out.println();
        }
    }
}
