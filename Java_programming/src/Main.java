import java.lang.*;
public class Main {
    public static void main(String[] args) {
        int[] arr={4,5,6,7,0,1,2,3};
        rotatedSort(arr,0,0,arr.length-1);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
    public static int rotatedSort(int[] arr,int tar,int si,int ei){
        if(si>ei){
            return -1;
        }
        int mid =si +(ei-si)/2;
        if(tar==arr[mid]){
            return mid;
        }
        // line 1
        if(arr[si]<=tar){
            if(arr[si]<=tar && tar <=arr[mid]){
                return rotatedSort(arr,tar,si,mid-1);
            }
            else{
                return rotatedSort(arr,tar,mid+1,ei);
            }
        }
        // line 2
        else{
            if(arr[ei]>=tar && tar>=arr[mid]){
                return rotatedSort(arr,tar,mid+1,ei);
            }
            else {
                return rotatedSort(arr,tar,si,mid-1);
            }
        }
    }
}



