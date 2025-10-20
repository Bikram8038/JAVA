import java.lang.*;
public class Main {
    public static void resursion(String st,int i,String ns){
       if(i== st.length()){
           System.out.println(ns);
           return;
       }
       char ch=st.charAt(i);

       if(ch-'0'==1){
           ns+="one ";
       } else if (ch-'0'==2) {
           ns+="two ";
       }else if (ch-'0'==3) {
           ns+="three ";
       }else if (ch-'0'==4) {
           ns+="four ";
       }else if (ch-'0'==5) {
           ns+="five ";
       }else if (ch-'0'==6) {
           ns+="six ";
       }else if (ch-'0'==7) {
           ns+="seven ";
       }else if (ch-'0'==8) {
           ns+="eight ";
       }else if (ch-'0'==9) {
           ns+="nine ";
       }else if (ch-'0'==0) {
           ns+="zero ";
       }
        resursion(st,i+1,ns);

    }
    public static void main(String[] args) {
//        int[] arr={2,3,5,7,9,6,5,3,2,2,1,3,4,5,6};

        String st="2025";
        resursion(st,0,"");

    }
}