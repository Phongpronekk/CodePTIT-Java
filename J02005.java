package codeptit;

import java.util.*;

public class J02005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[] a = new int[n];
        int[] b = new int[m];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        for (int i = 0; i < m; i++) b[i] = sc.nextInt();

        // Lưu các phần tử của b vào set
        Set<Integer> setB = new HashSet<>();
        for (int x : b) setB.add(x);

        // Tìm giao
        Set<Integer> res = new TreeSet<>(); // TreeSet để tự động sắp xếp tăng dần
        for (int x : a) {
            if (setB.contains(x)) res.add(x);
        }

        // In kết quả
        for (int x : res) System.out.print(x + " ");
    }
}
