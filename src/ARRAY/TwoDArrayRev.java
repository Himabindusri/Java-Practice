package ARRAY;

import java.util.Scanner;

public class TwoDArrayRev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int col = sc.nextInt();
        int arr[][] =new int[rows][col];
        for(int i=0;i<rows;i++) {
            for(int j=0;j<col;j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        for (int i=0;i<rows;i++) {
            if(i%2==0) {
                for(int j=0;j<col;j++) {
                    System.out.print(arr[i][j] + " ");
                }
                System.out.println();
            }
            else{
                for(int j=col-1;j>=0;j--) {
                    System.out.print(arr[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}
