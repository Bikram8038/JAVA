package Greedy_Algorithms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class activity_selection {
    public static void main(String[] args) {
        int[] start={1,3,0,5,8,5};
        int[] end={2,4,6,7,9,9};

        int[][] activities=new int[start.length][3];
        for (int i = 0; i < start.length; i++) {
            activities[i][0]=i;
            activities[i][1]=start[i];
            activities[i][2]=end[i];
        }
        //sorting by end array
        Arrays.sort(activities, Comparator.comparing(o-> o[2]));  // using lambda function

        //end time basic sort
        int maxAct=0;
        ArrayList<Integer> ans=new ArrayList<>();

        // for 1st
        maxAct=1;
        ans.add(activities[0][0]);
        int lstEnd=activities[0][2];

        for (int i = 1; i < activities.length; i++) {
            if(activities[i][1]>=lstEnd){
                maxAct++;
                ans.add(activities[i][0]);
                lstEnd=activities[i][2];
            }
        }
        System.out.println("Max Activity : "+maxAct);
        for (int i = 0; i < ans.size(); i++) {
            System.out.print("A"+ ans.get(i) +" ");
        }
    }
}
