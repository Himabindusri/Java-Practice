package ARRAY;

import java.util.Scanner;

public class MaximumEle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int col = sc.nextInt();
        int arr[][] = new int[rows][col];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < col; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < col; j++) {
               if(arr[i][j]>max) {
                   max = arr[i][j];
               }
            }
        }
        System.out.println(max);

    }
}
