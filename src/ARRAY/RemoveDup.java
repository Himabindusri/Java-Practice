package ARRAY;

import java.util.Scanner;

public class RemoveDup {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input  = sc.nextLine();
        String str[] = input.split(" ");
        int arr[] = new int[str.length];
        for(int i=0;i<str.length;i++){
            arr[i] = Integer.parseInt(str[i]);
        }

        for(int i=0;i<arr.length;i++) {
            boolean dup=false;

            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    dup = true;
                    break;
                }
            }


            if (!dup) {
                System.out.print(arr[i] + " ");
            }
        }

    }
}
