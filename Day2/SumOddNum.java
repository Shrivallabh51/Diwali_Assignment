import java.util.Scanner;

public class SumOddNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of n: ");
        int n = sc.nextInt();

        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += (2 * i - 1); // odd numbers are 1, 3, 5, ...
        }

        System.out.println("Sum of first " + n + " odd numbers = " + sum);
        sc.close();
    }
}
