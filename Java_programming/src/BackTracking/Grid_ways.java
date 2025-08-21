package BackTracking;

public class Grid_ways {
    public static void main(String[] args) {
        int row=3;
        int col=3;
        int ways=gridWays(0,0,row,col);
        System.out.println("Total path source to destiny : "+ways);
    }
    public static int gridWays(int i,int j, int n, int m){
        if(i==n-1 && j== m-1){
            return 1;
        }
        if(i==n || j==m){
            return 0;
        }
        int rw=gridWays(i,j+1,n,m);
        int dw=gridWays(i+1,j,n,m);
        return rw+dw;
    }
}