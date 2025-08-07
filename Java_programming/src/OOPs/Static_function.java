package OOPs;

import OOPs.Static_function_class.*;

public class Static_function {
    public static void main(String[] args) {

//       Newclass.num=100; // can not change private value
        System.out.println(Newclass.getnum());   // getnum is a static function

        Newclass s1= new Newclass("Bikram");
        System.out.println(s1.getnum());        //num 1
        Newclass s2= new Newclass("Bikram");
        System.out.println(s2.getnum());        //num 2
        Newclass s3= new Newclass("Bikram");
        System.out.println(s3.getnum());        //num 3
    }
}
