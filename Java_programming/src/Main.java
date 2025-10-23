import java.lang.*;
public class Main {
    public static void marge(int[] arr, int s,int mid, int l){
        int i=s;
        int j=mid+1;
        int[] narr=new int[l-s+1];
        int k=0;
        while (i<=mid && j<=l){
            if(arr[i]<arr[j]){
                narr[k]=arr[i];
                i++;
            }
            else {
                narr[k]=arr[j];
                j++;
            }
            k++;
        }
        while (i<=mid){
            narr[k]=arr[i];
            i++;
            k++;
        }
        while (j<=l){
            narr[k]=arr[j];
            k++;
            j++;
        }
        for (k = 0,i=s; k < narr.length ; k++,i++) {
            arr[i]=narr[k];
        }
    }
    public static void resursion(int[] arr, int i, int j){
        if(i>=j){
            return;
        }
        int mid=i+(j-i)/2;
        resursion(arr,i,mid);
        resursion(arr,mid+1,j);
        marge(arr,i,mid,j);
    }
    public static void main(String[] args) {
        int[] arr={6,3,9,5,2,8};
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        System.out.println();
        System.out.println();
        resursion(arr,0,arr.length-1);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}



