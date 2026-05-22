package ARRAY;

import java.util.Scanner;

public class LargestEle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int max = Integer.MIN_VALUE;
        for(int i=0;i<n;i++) {
            if(arr[i]>max) {
                max = arr[i];
            }
        }
        System.out.println(max);
    }

    public static class LargestEleArr {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
           int arr[] = new int[n];
           for(int i=0;i<n;i++) {
               arr[i] = sc.nextInt();
           }
           int first  = Integer.MIN_VALUE;
           int second  = Integer.MIN_VALUE;
           for(int num : arr) {
               if(num>first){
                   second = first;
                   first = num;
               }
               else if(num>second && num!=first) {
                   second = num;
               }

           }
           System.out.println("SECOND LARGEST ELEMENT : " + second);
        }

    }
}
