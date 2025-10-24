import java.lang.*;
public class Main {
    public static void main(String[] args) {
        int[] arr={5,2,3,4,8,6,7,1};
        mergeSort(arr,0,arr.length);
    }
    public static void mergeSort(int[] arr,int fi,int lst){
        if(fi>=lst){
            return;
        }
        int mid=fi+(lst-fi)/2;
        mergeSort(arr,fi,mid);
        mergeSort(arr,mid+1,lst);
        merge(arr,fi,mid,lst);
    }
    public static void merge(int[] arr,int f,int m,int l){

    }
}



