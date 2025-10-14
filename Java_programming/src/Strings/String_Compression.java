package Strings;

public class String_Compression {
    public static void commpress(String st){
        String newst="";
        for (int i = 0; i < st.length(); i++) {
            Integer count=1;
            while(i<st.length()-1 && st.charAt(i)==st.charAt(i+1)){
                count++;
                i++;
            }
            newst+=st.charAt(i);
            if(count>1){
                newst+=count.toString();
            }
        }
        System.out.println(newst);
    }

    public static void main(String[] args) {
        String st="aaabbbccddde";
        commpress(st);
    }
}
