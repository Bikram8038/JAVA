package Strings;

public class String_Compression {
    public static void main(String[] args) {
        String st="aaabbbccddd";
        char[] arr=new char[26];
        for (int i = 0; i < st.length(); i++) {
            int j=0;
            while(j<=arr.length){
                if (st.charAt(i)!=arr[i]){
                    arr[i]=st.charAt(i);
                }
                j++;
            }

        }
    }
}
