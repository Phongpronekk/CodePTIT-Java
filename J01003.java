package codeptit;
import java.util.Scanner;

public class J01003 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        
        if (a == 0 && b != 0) {
            System.out.println("VN");   // vô nghiệm
        } 
        else if (a == 0 && b == 0) {
            System.out.println("VSN");  // vô số nghiệm
        } 
        else {
            float ans = - (float)b / a; // chú ý ép kiểu để tránh chia nguyên
            System.out.printf("%.2f", ans);
        }
    }
}
