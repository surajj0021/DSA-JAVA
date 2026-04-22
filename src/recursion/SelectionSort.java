package recursion;

import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr={1,2,3,4};

        Selection(0,0,arr,0);
        System.out.println(Arrays.toString(arr));
    }
    private static void Selection(int i,int j,int[] arr,int mini){
        if(i==arr.length-1) return;

        if(j<arr.length){
            if(arr[mini]>arr[j]) mini=j;
            Selection(i,j+1,arr,mini);
        }else{
            int temp=arr[i];
            arr[i]=arr[mini];
            arr[mini]=temp;
            Selection(i+1,i+1,arr,i+1);
        }
    }

}
