package Strings;

import java.util.Arrays;

public class Anagrams {
    public static void checkAnagrams(String st1,String st2){

        if(st1.length()==st2.length()){
            String str1=st1.toLowerCase();
            String str2=st2.toLowerCase();
            //convert into array
            char[] arr1=str1.toCharArray();
            char[] arr2=str2.toCharArray();
            //array sort
            Arrays.sort(arr1);
            Arrays.sort(arr2);
            //compare between two arrays
            boolean result= Arrays.equals(arr1, arr2);

            if (result){
                System.out.println("Anagrams");
            }
            else
                System.out.println("Not Anagrams");
        }
        else
            System.out.println("Lengths are not equal");
    }
    public static void main(String[] args) {
        String st="rRra";
        String st2="Rarr";
        checkAnagrams(st,st2);
    }
}
