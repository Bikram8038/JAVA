import java.lang.*;
public class Main {
    public static void main(String[] args) {
        String[] arr={"sun","earth","mercury","mars"};
        mergeSort(arr,0,arr.length-1);
        for (int i = 0; i <arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

}



