package Sorting;

public class CountingSort {
    public static void countingSort(int[] arr){
        //find max value
        int length=Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            length=Math.max(length,arr[i]);
        }
        //count element frequency
        int[] count=new int[length+1];
        for (int i = 0; i < arr.length; i++) {
            int elem=arr[i];
            count[elem]++; //frequency++
        }
        // sorting
        int j=0;
        for(int i = 0; i < count.length; i++) {
            while(count[i]>0){
                arr[j]=i;
                count[i]--; // frequency --
                j++;
            }
        }
    }
    public static void main(String[] args) {
        int[] arr={5,4,1,3,2};
        print(arr);
        countingSort(arr);
        print(arr);
    }

    public static void print(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
