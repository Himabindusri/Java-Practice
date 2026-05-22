import java.util.Scanner;

public class ReverseNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rev = 0;
        while(n>0) //  while(n!=0)//
            {
            int digit = n%10; // get the last digit//
            rev = rev*10+digit; // build reversed number
            n = n/10;  // remove last digit

        }
        System.out.println(rev);


    }
}
