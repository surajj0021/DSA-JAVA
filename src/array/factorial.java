package array;

import java.util.Scanner;

public class factorial {

    public static int fact(int n){
        int ans=1;

        if(n<=0) return -1;

        for(int i=2;i<=n;i++){
            ans=ans*i;
        }
        return ans;
    }


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter the value of N ");
        int n=sc.nextInt();

        int ans=fact(n);
        System.out.println("the factorial of "+n +" is " +ans);
    }
}
