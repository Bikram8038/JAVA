package Recursion;

import java.util.Scanner;

public class keypadCombination {
    public static String[] keypad={".","abc","efg","hij","klm","nop","qrs","tuv","wxy","z"};
    static void printCombo(String str,int idx, String combi){
        if(idx==str.length()){
            System.out.println(combi);
            return;
        }
        char currChar=str.charAt(idx);
        String map=keypad[currChar -'0']; //
        for (int i = 0; i <map.length() ; i++) {
            printCombo(str, idx+1, combi+map.charAt(i));
        }
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("0='.' ,1='abc', 2='def' ,3='ghi', 4='jkl' 5='mno',6='pqr',7='stu',8='vwx',9='yz' ");
        System.out.print("Enter number : ");
        String str= input.next();
        printCombo(str,0,"");
    }
}
