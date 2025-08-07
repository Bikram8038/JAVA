package OOPs;
import java.util.*;
public class Dynamic_array {
    public static class ArrayList{
        int[] arr=new int[2];
        int index=0;
        int size=0;
        public void add(int ele){
            if(size== arr.length){
                int[] newarr=Arrays.copyOf(arr,arr.length*2);
                arr=new int[newarr.length];
                arr=Arrays.copyOf(newarr,newarr.length);
            }
            arr[index]=ele;
            index++;
            size++;
        }
        public void set(int idx,int ele){
            arr[idx]=ele;
        }
    }
    public static void main(String[] args) {
        ArrayList arr1=new ArrayList();
        arr1.add(1);
        arr1.add(2);
        System.out.println(arr1.size);
        arr1.add(5);
        System.out.println(arr1.size);

        System.out.println(arr1.arr[0]);
        arr1.set(0,10);  // 0 idx 10 value

        System.out.print(" Array elements : ");
        for (int i = 0; i <arr1.size ; i++) {
            System.out.print(arr1.arr[i] +" ");
        }
    }
}
