package OOPs;

import java.util.Scanner;

public class fraction {
    public static Fraction add(Fraction s1,Fraction s2){
        int numerator=s1.num*s2.dem +s2.num*s1.dem;
        int denominator=s1.dem* s2.dem;
        Fraction s3=new Fraction();
        s3.num=numerator;
        s3.dem=denominator;
        return s3;
    }
    public static int gcd(int num,int dem){
        int min=Math.min(num,dem);
        for (int i = min; i>=1 ; i--) {
            if(num%i==0 && dem%i==0){
                return i;
            }
        }
        return min;
    }

    public static void simplify(Fraction s){
        int hcf=gcd(s.num,s.dem);
        s.num/=hcf;
        s.dem/=hcf;
    }

    public static class Fraction {
        int num; // numerator
        int dem; // denominator
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number(numerator  denominator) : ");
        Fraction s1=new Fraction();
        s1.num=input.nextInt();
        s1.dem=input.nextInt();
//        simplify(s1);
//        System.out.println(s1.num+"/"+s1.dem);

        System.out.print("Enter second number(numerator  denominator) : ");
        Fraction s2=new Fraction();
        s2.num=input.nextInt();
        s2.dem=input.nextInt();
//        simplify(s2);
//        System.out.println(s2.num+"/"+s2.dem);

        System.out.print(s1.num+"/"+s1.dem+" + "+s2.num+"/"+s2.dem);

        s1=add(s1,s2); // result store in s1
        simplify(s1);
        System.out.print(" Result is : "+s1.num+"/"+s1.dem);
    }
}
