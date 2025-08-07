package Operator;

public class Bit_mod_Set {
    public static void main(String[] args) {
        int n=5;
        int pos=1;
        int bitMask=1<<pos;
        int newNum= n | bitMask;
        System.out.println(newNum);
    }
}
