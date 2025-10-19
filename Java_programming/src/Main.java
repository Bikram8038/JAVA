import java.lang.*;
import java.util.*;

public class Main {
    public static String resursion(String st,String nst,int m,boolean[] map){
       if(m==st.length()){
           return nst;
       }
       char ch=st.charAt(m);
       if(map[ch-'a']==true){
           return resursion(st,nst,m+1,map);
       }
       else{
           map[ch-'a']=true;
           return resursion(st,nst+ch,m+1,map);
       }
    }
    public static void main(String[] args) {
        String st="bikramrambikpbikpal";
        boolean[] map=new boolean[26];
        String num=resursion(st,"",0,map);
        System.out.println(num);
    }
}