import java.util.Scanner;
class palindromelessthanN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        for (int i = 1; i < N; i++) {
            int temp = i, rev = 0;
            while (temp > 0) {
                rev = rev * 10 + temp % 10;
                temp = temp / 10;
            }
            if (rev == i) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}