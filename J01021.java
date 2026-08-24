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
public class J01021 {

    /**
     * @param args the command line arguments
     */
    public static final int mod = (int)1e9 + 7;
    
    public static long binPow(int a, long b)
    {
        if(b == 0) return 1;
        long x = (long)binPow(a, b/2);
        if(b % 2 == 0) return (x * x) % mod;
        return ((x * x) % mod * a) % mod;
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        while(true)
        {
            int a = sc.nextInt();
            long b = sc.nextLong();
            if(a == 0 && b == 0) break;
            
            System.out.println(binPow(a, b));
        }
    }
    
}
