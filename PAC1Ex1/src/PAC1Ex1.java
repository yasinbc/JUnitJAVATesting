import java.util.Scanner;

public class PAC1Ex1 {

    public static long stirling(int n, int k) {

        // Casos base
        if(n == k || (n == 0 && k == 0) ) return 1;
        if(k == 0 && n > 0) return 0;
        //if (n == 0 & k == 0) return 1;
        //if (n == 0 or k == 0) return 0;

        if (n == k) return 0;

        if (k >= n) return 0;

        return  stirling(n - 1, k - 1) + k * stirling(n - 1, k);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n, k;

        do {
            System.out.print("Enter n (n >= 0): ");
            n = scanner.nextInt();
        } while (n < 0);

        do {
            System.out.print("Enter k (0 <= k <= n): ");
            k = scanner.nextInt();
        }while (n >= 0 && k >= 0 && k > n);
        //} while (k < 0 || k < n);

        System.out.println(
                "S(" + n + ", " + k + ") = " + stirling(n, k)
        );
    }
}