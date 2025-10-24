import java.lang.*;
public class Main {
    public static void main(String[] args) {
        int[] arr={0,2,3,4,8,6,7,1};
        QuickSort(arr,0,arr.length-1);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
    public static void QuickSort(int[] arr,int str,int end){
        if(str>=end){
            return;
        }
        int pivot=partition(arr,str,end);
        QuickSort(arr,str,pivot-1);
        QuickSort(arr,pivot+1,end);
    }
    public static int partition(int[] arr,int st,int lst){
        int pivot=arr[lst];
        int i=st;
        int j=st;
        while (i<lst){
            if(arr[i]<=pivot){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;
            }
            i++;
        }
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;

        return j;
    }

}



