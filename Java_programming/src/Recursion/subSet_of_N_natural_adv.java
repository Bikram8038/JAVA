//Print all the subsets of a set of first n natural numbers.
//time complexity is O(2^n)
package Recursion;
import java.util.*;
public class subSet_of_N_natural_adv {
    static void printElem(ArrayList<Integer> subset){
        for (int i = 0; i < subset.size(); i++) {
            System.out.print(" "+subset.get(i));
        }
        System.out.println();
    }
    static void printSub(int n, ArrayList<Integer> subSet){
        if(n==0){
            //System.out.println(subSet);
            printElem(subSet); // for print all elements
            return;
        }
        // for add element
        subSet.add(n);
        printSub(n-1,subSet);
        // for not add element
        subSet.removeLast();
        printSub(n-1,subSet);
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n= input.nextInt();
        ArrayList<Integer> subSet=new ArrayList<>(); // to store all elements
        printSub(n,subSet);
    }
}
