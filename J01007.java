/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.Scanner;

/**
 *
 * @author admin
 */
public class J01007 {

    /**
     * @param args the command line arguments
     */
    static long[] f = new long[105];
    static boolean fibo(long n)
    {
        if(n == 0 || n == 1) return true;
        f[0] = 0;
        f[1] = 1;
        for(int i=2; i<100; i++)
        {
            f[i] = f[i-1] + f[i-2];
            if(n == f[i]) return true;
        }
        return false;
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0)
        {
            long n = sc.nextLong();
            if(fibo(n)) System.out.println("YES");
            else System.out.println("NO");
        }
    }
    
}
