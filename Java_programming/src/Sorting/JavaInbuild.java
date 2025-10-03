package Sorting;
import java.util.Arrays;
import java.util.Collections;

// time complexity => O(n Log n );
public class JavaInbuild {
    public static void main(String[] args) {
        int[] arr={7,5,8,4,3,2,1,9};
        Integer[] arr2={7,5,8,4,3,2,1,9};

//        Arrays.sort(arr); // for ascending

        Arrays.sort(arr2,Collections.reverseOrder());
        print(arr2);
    }
    public static void print(Integer[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(" "+arr[i]);
        }
        System.out.println();
    }
}
