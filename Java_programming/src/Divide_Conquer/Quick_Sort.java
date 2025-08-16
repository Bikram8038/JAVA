package Divide_Conquer;

public class Quick_Sort {
    public static void main(String[] args) {
        int[] arr={7,5,1,3,4,9,6};
//        System.out.println(arr[arr.length-1]);
        quickSort(arr,0, arr.length-1);
        display(arr);
    }
    public static void quickSort(int[] arr, int fi,int li){
        if(fi>=li){
            return;
        }
        int pivot=partition(arr,fi,li);
        quickSort(arr,fi,pivot-1);
        quickSort(arr,pivot+1,li);
    }
    public static int partition(int[] arr,int fi,int li){
        int pi=arr[li];
        int j=fi-1;
        for (int i = fi; i < li; i++) {
            if(arr[i]<=pi){
                j++;
//                swap(arr[j],arr[i]);
                int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
            }
        }
        j++;
//        swap(arr[li],arr[j]);
        int temp=pi;
        arr[li]=arr[j];
        arr[j]=temp;

        return pi;
    }
//    public static void swap(int a,int b){
//        int temp=a;
//        a=b;
//        b=temp;
//    }
    public static void display(int[] arr){
        for (int i = 0; i < arr.length-1; i++) {
            System.out.print(arr[i]+" ");
        }
    }

}
