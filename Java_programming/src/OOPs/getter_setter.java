// getter to get or read private datatype.
// setter to change private datatype.

package OOPs;

import Codes.Students;

public class getter_setter {
    public static void main(String[] args) {
        Students s1= new Students();

        System.out.println(s1.getRoll()); // get roll number

        s1.setRoll(72); // set roll number
        System.out.println(s1.getRoll());
    }
}
