package Array_2D;

public class Spiral_print {
    public static void printSpiral(int[][] arr){
        int startRow=0;
        int startCol=0;
        int endRow=arr.length-1; //4-1 = 3
        int endCol=arr[0].length-1; // 3
        while(startRow<=endRow && startCol<=endCol){
            //top elements
            for (int i = startCol; i <=endCol ; i++) {
                System.out.print(arr[startCol][i]+" ");
            }
            //right side
            for (int i = startRow+1; i <=endRow ; i++) {
                System.out.print(arr[i][endRow]+" ");
            }
            //bottom side
            for (int i = endCol-1; i >=startCol ; i--) {
                if(startRow==endRow){
                    break;
                }
                System.out.print(arr[endCol][i]+" ");
            }
            //left side
            for (int i = endRow-1; i > startCol ; i--) {
                if (startCol==endCol){
                    break;
                }
                System.out.print(arr[i][startRow]+" ");
            }
            startRow++;
            startCol++;
            endRow--;
            endCol--;
        }
    }
    public static void main(String[] args) {
        int[][] matrix={
                {1 ,2 ,3 ,4 },
                {5 ,6 ,7 ,8 },
                {9 ,10,11,12},
                {13,14,15,16}
        };
        printSpiral(matrix);
    }
}
