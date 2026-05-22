package ARRAY;

import java.util.Scanner;

public class CountFreqEachEle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        //freq logic//
        for(int i=0;i<n;i++) {
             boolean alreadyPrinted=false;
             //check prev ele//
            for(int j=0;j<n;j++) {
                if(arr[i]== arr[j]){
                    alreadyPrinted = true;
                    break;
                }
            }
            if(alreadyPrinted) {
                continue;
            }
            int count = 0;
            //count freq//
            for(int k=0;k<n;k++) {
                if(arr[i]==arr[k]) {
                    count++;
                }

            }
            System.out.println(arr[i] + " " + count);


        }

        }
}
