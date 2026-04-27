package recursion;

import java.util.ArrayList;

public class Subset {
    public static void main(String[] args) {
        int[] arr={1,2,3};

        subset(arr,0,new ArrayList<>());
    }

    static void subset(int[] arr,int idx,ArrayList<Integer> ans){

        if(idx==arr.length){
            System.out.println(ans);
            return;
        }

        //include
        ans.add(arr[idx]);
        subset(arr,idx+1,ans);

        //backtrack
        ans.removeLast();
        subset(arr,idx+1,ans);
    }
}
