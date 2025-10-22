package Strings;

public class contiguous_substring {
    public static void resursion(String st,int i,String ns){
        if(i==st.length()){
            return;
        }
        String s="";
        for (int j = i; j <st.length() ; j++) { // abcab
            s+=st.charAt(j);
            System.out.println(s);
        }
        System.out.println();
        resursion(st,i+1,ns); //  0 1 2 3 4
    }
    public static void main(String[] args) {
        String st="abcab";
        resursion(st,0,"");
    }
}
