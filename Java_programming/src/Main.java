import java.lang.*;
public class Main {
    public static void main(String[] args) {
        int[] arr={5,2,3,4,8,6,7,1};
        mergeSort(arr,0,arr.length-1);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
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
        int i=f;
        int j=m+1;
        int k=0;
        int[] temp=new int[l-f+1];
        while(i<=m && j<=l){
            if(arr[i]<=arr[j]){
                temp[k]=arr[i];
                i++;
            }
            else {
                temp[k]=arr[j];
                j++;
            }
            k++;
        }
        while (i<=m){
            temp[k]=arr[i];
            i++;
            k++;
        }
        while(j<=l){
            temp[k]=arr[j];
            j++;
            k++;
        }
        for (k=0,i=f; k < temp.length; k++,i++) {
            arr[i]=temp[k];
        }
    }
}



