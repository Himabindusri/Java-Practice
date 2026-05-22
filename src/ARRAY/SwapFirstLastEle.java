package ARRAY;

import java.util.Scanner;

public class SwapFirstLastEle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String str[] = input.split(" ");
        int arr[] = new int[str.length];
        for(int i=0;i<str.length;i++) {
            arr[i]=Integer.parseInt(str[i]);
        }


        int temp = arr[0];
        arr[0] = arr[arr.length-1];
        arr[arr.length-1] = temp;
        for(int num : arr) {
            System.out.print(num + " ");
        }
    }
}
