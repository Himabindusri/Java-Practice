package ARRAY;
import java.util.Scanner;

    public class MatrixMul{

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            int rows = sc.nextInt();


            int[][] arr = new int[rows][2];
            int x  =sc.nextInt();
            int y = sc.nextInt();

            // Input
            for (int i = 0; i < rows; i++) {

                for (int j = 0; j < 2; j++) {

                    arr[i][j] = sc.nextInt();
                }
            }

            // Multiply and print
            for (int i = 0; i < rows; i++) {

                arr[i][0] *= x;

                arr[i][1] *= y;

                System.out.print(arr[i][0] + " " + arr[i][1]);

                // Avoid comma after last element
                if (i < rows - 1) {
                    System.out.print(",");
                }
            }
        }
    }
