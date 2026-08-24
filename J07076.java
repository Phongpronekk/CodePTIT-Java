package codeptit;

import java.util.*;
import java.io.*;

public class J07076 {

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MATRIX.in"));

        int t = Integer.parseInt(sc.nextLine());

        while (t-- > 0) {
            String[] tmp = sc.nextLine().trim().split("\\s+");
            int n = Integer.parseInt(tmp[0]);
            int m = Integer.parseInt(tmp[1]);
            int c = Integer.parseInt(tmp[2]) - 1; // cột cần sắp xếp (0-based)

            int[][] a = new int[n][m];

            // đọc ma trận (dù input 1 dòng hay nhiều dòng đều OK)
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    a[i][j] = sc.nextInt();
                }
            }

            // lấy cột cần sắp xếp
            ArrayList<Integer> col = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                col.add(a[i][c]);
            }

            // sắp xếp cột
            Collections.sort(col);

            // gán lại vào ma trận
            for (int i = 0; i < n; i++) {
                a[i][c] = col.get(i);
            }

            // in ma trận
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    System.out.print(a[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}
