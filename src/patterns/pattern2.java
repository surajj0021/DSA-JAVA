package patterns;
//****
//***
//**
//*

public class pattern2 {
    public static void main(String[] args) {
        int n=4;
        int m=5;

        for (int i=n;i>0;i--){
            for(int j=i;j>0;j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
