package codeptit;
import java.util.Scanner;

public class J01014 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long n = sc.nextLong();
            long res = -1;

            // chia hết cho 2
            while (n % 2 == 0) {
                res = 2;
                n /= 2;
            }

            // chia hết cho các số lẻ
            for (long i = 3; i * i <= n; i += 2) {
                while (n % i == 0) {
                    res = i;
                    n /= i;
                }
            }

            // nếu n > 1 thì chính n là số nguyên tố lớn nhất
            if (n > 1) res = n;

            System.out.println(res);
        }
    }
}
