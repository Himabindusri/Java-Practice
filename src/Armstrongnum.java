import java.util.Scanner;

public class Armstrongnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        int original = num;

        // Count digits
        int count = 0;
        int temp = num;
        while (temp != 0) {
            count++;
            temp /= 10;
        }

        // Calculate sum of powers
        int sum = 0;
        temp = num;

        while (temp != 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, count);
            temp /= 10;
        }

        // Check Armstrong
        if (sum == original) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not Armstrong Number");
        }
    }
}