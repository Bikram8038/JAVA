package Sorting;

public class All_IN_ONE {
    public static void bubbleSort(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length-1; j++) {
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
    public static void selectionSort(int[] arr){
        for (int i = 0; i < arr.length-1; i++) {
//            int minVal=i;
            for (int j = i+1; j < arr.length ; j++) {
                if(arr[i]>arr[j]){
//                    minVal=j;
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
            // swap
//            int temp=arr[i];
//            arr[i]=arr[minVal];
//            arr[minVal]=temp;
        }
    }
    public static void insertionSort(int[] arr){
        for (int i = 1; i < arr.length ; i++) {
            int curr=arr[i];
            int prev=i-1;
            while (prev>=0 && arr[prev]>curr){
                arr[prev+1]=arr[prev];
                prev--;
            }
            arr[prev+1]=curr;
        }
    }
    public static void main(String[] args){
        int[] arr={5,4,1,3,2};
        printArr(arr);
//        bubbleSort(arr);
//        selectionSort(arr);
        insertionSort(arr);
        printArr(arr);


    }
    public static void printArr(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(" "+arr[i]);
        }
        System.out.println();
    }
}
