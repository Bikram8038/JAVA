//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] start={1,3,0,5,8,5};
        int[] end={2,4,6,7,9,9};

        // for 1st
        int maxAct=0;
        int firstEl=start[0];
        int endElm=end[0];
        for (int i = 1; i < end.length; i++) {
            if(start[i]>=endElm){
                maxAct++;
                endElm=end[i];
            }
        }
        System.out.println(count);
    }
}