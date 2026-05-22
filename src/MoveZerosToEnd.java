import java.util.Scanner;

public class MoveZerosToEnd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=1;i<n;i++) {
            arr[i] = sc.nextInt();
        }
        int index = 0;
        //move non zeros elements forward//
        for(int i=0;i<n;i++) {
            if(arr[i] !=0) {
                arr[index] = arr[i];
                index++;
            }

        }
        while(index<n) {
            arr[index] = 0;
            index++;
        }
        for(int num : arr) {
            System.out.println(num);
        }

    }
}