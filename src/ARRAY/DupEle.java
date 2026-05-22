package ARRAY;

import java.util.Scanner;

public class DupEle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            boolean dup = false;
            for(int k=0;k<i;k++) {
                if(arr[i]==arr[k]){
                    dup=true;
                    break;
                }


            }
            if(dup){
                continue;
            }
            //count the freq//
            int count = 0;
            for(int j=0;j<n;j++) {
                if(arr[i]==arr[j]){
                    count++;
                }

            }
            if(count>1) {
                System.out.println(arr[i] + " ");
            }

        }
    }
}
