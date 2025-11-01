import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] start={1,3,0,5,8,5};
        int[] end={2,4,6,7,9,9};

        int maxAct=0;
        ArrayList<Integer> ans=new ArrayList<>();

        // for 1st
        maxAct=1;
        ans.add(0);
        int lstEnd=end[0];

        for (int i = 1; i < end.length; i++) {
            if(start[i]>=lstEnd){
                maxAct++;
                lstEnd=end[i];
                ans.add(i);
            }
        }
        System.out.println(maxAct);
        for (int i = 0; i < ans.toArray().length; i++) {
            System.out.print("A"+ ans.get(i) +" ");
        }
    }
}