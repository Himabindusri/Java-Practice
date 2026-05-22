import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n = n1;

        int rev = 0;
        while(n!=0) {
            int digit = n%10;
            rev = rev*10+digit;
            n = n/10;

        }
        if(rev==n1) {
            System.out.println("Palindrome");
        }
        else {
            System.out.println("Not Palindrome");
        }


    }
}
