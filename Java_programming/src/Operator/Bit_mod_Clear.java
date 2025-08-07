package Operator;

public class Bit_mod_Clear {
    public static void main(String[] args) {
        int n=5;
        int pos=2;
        int bitMask=1<<pos;
        int notBM=~(bitMask);
        int newNum= notBM & n;
        System.out.println(newNum);
    }
}
