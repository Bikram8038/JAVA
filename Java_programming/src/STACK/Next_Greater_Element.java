package STACK;

import java.util.Stack;

public class Next_Greater_Element {
    public static void main(String[] args) {
        int[] arr={6,8,0,1,3};
        Stack<Integer> s=new Stack<>();
        int[] nxtGreater=new int[arr.length];
        for (int i =arr.length-1;i>=0; i--) { // for next Greater Right
            //1. while
            while (!s.isEmpty() && arr[s.peek()]<=arr[i]){  //s.peek() => element idx
                s.pop();
            }
            //step2: if-else
            if(s.isEmpty()){
                nxtGreater[i]=-1;
            }
            else {
                nxtGreater[i]=arr[s.peek()];
            }
            // step 3 :idx push in s
            s.push(i);
        }
        //print next greater elements
        for (int i = 0; i < nxtGreater.length; i++) {
            System.out.print(nxtGreater[i]+" ");
        }
        System.out.println();
    }
}
