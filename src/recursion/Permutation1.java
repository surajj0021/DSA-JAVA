package recursion;

import java.util.ArrayList;

public class Permutation1 {
    public static void main(String[] args) {
        int[] arr={1,2,3};

            ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
            ArrayList<Integer> temp=new ArrayList<>();
            boolean[] freq=new boolean[arr.length];

            permute(arr,ans,temp,freq);

        System.out.println(ans);
    }

    public static void  permute(int[] arr,ArrayList<ArrayList<Integer>> ans,ArrayList<Integer> temp,boolean[] freq){

        if(temp.size()==arr.length){
            ans.add(new ArrayList<>(temp)); //expain me this line
            return;
        }

        for(int i=0;i<arr.length;i++){
            if(!freq[i]){
                freq[i]=true;
                temp.add(arr[i]);
                permute(arr,ans,temp,freq);
                temp.removeLast();
                freq[i]=false;
            }
        }
    }

}

//TC n!
//SC n