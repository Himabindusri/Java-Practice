package ARRAY;

import java.util.Scanner;

public class TwoArrIndexSumInArr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int arr1[] = new int[n];
        int arr2[] = new int[n];
        int res[]  =new int[n];
        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            arr2[i] = sc.nextInt();
        }
        int index = sc.nextInt();
        res[index] = arr1[index]+arr2[index];
        for(int num : res) {
            System.out.print(num + " ");
        }
    }
}

