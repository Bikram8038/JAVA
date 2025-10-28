import java.lang.*;
public class Main {
    public static void main(String[] args) {
        String[] arr={"sun","earth","mercury","mars"};
        mergeSort(arr,0,arr.length-1);
        for (int i = 0; i <arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
    public static void mergeSort(String[] arr,int si,int ei){
        if(si>=ei){
            return;
        }
        int mid=si+(ei-si)/2;
        mergeSort(arr,si,mid);
        mergeSort(arr,mid+1,ei);
        merge(arr,mid,si,ei);
    }
    public static void merge(String[] arr,int mid,int si,int ei){
        String[] narr=new String[ei-si+1];
        int i=si;
        int j=mid+1;
        int k=0;
        while (i<=mid && j<=ei){
            if(arr[i].compareTo(arr[j])<0){
                narr[k]=arr[i];
                i++;
                k++;
            }
            else{
                narr[k]=arr[j];
                j++;
                k++;
            }
        }
        while (i<=mid){
            narr[k]=arr[i];
            i++;
            k++;
        }
        while(j<=ei){
            narr[k]=arr[j];
            j++;
            k++;
        }
        for ( k = 0,i=si; k < narr.length ; k++,i++) {
            arr[i]=narr[k];
        }
    }
}



