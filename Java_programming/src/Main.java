import java.lang.*;

public class Main {
    static void find(int[] arr){
        int f=0,ls= arr.length-1;
        while(f<=ls){
            int temp=arr[f];
            arr[f]=arr[ls];
            arr[ls]=temp;
            f++;
            ls--;
        }
    }
  public static void main(String[] args){
    int[] arr={1,2,3,4,5,6,7,8};
    find(arr);
      for (int i = 0; i < arr.length ; i++) {
          System.out.print(arr[i]);
      }
  }
}