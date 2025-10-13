import java.lang.*;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        String st="hi, i am bikram";
        StringBuilder ns= new StringBuilder("");
        ns.append(Character.toUpperCase(st.charAt(0)));
//        System.out.println(ns);
        for (int i =1; i < st.length(); i++) {
            if(st.charAt(i-1)==' '){
                ns.append(Character.toUpperCase(st.charAt(i)));
            }
            else
                ns.append(st.charAt(i));
        }
        System.out.println(ns);
    }
}