package ARRAY;

import java.util.Scanner;

public class TwoDArrAbg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int col  =sc.nextInt();
        int arr[][] = new int[rows][col];
        for(int i=0;i<rows;i++) {
            for(int j=0;j<col;j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        for(int i=0;i<rows;i++) {
            int sum=0;
            for(int j=0;j<col;j++) {
                sum+=arr[i][j];
            }
            double avg = sum/col;
            System.out.println(avg);
        }



    }
}
