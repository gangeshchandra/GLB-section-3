import java.util.Scanner;
class arrayreverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + n % 10;   // take last digit, add to rev
            n = n / 10;                // remove last digit
        }
        System.out.println(rev);
    }
}