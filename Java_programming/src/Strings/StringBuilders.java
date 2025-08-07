package Strings;

public class StringBuilders {
    public static void main(String[] args){
        StringBuilder sb=new StringBuilder("Bikram");
        System.out.println(sb);
        System.out.println(sb.charAt(0));

        sb.setCharAt(0,'V');
        System.out.println(sb);

        sb.insert(0,'P');
        System.out.println(sb);

        sb.append('p');
        sb.append('a');
        sb.append('l');
        System.out.println(sb);

        sb.delete(0,4); // 0 to n-1
        System.out.println(sb);
    }
}
