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
public class J01022 {

    /**
     * @param args the command line arguments
     */
    public static long[] f = new long[93];
    
    public static void fibo()
    {
        f[1] = f[2] = 1L;
        for(int i=3; i<93; i++)
        {
            f[i] = f[i-1] + f[i-2];
        }
    }
    
    public static char div(int n, long k)
    {
        if(n == 1) return '0';
        if(n == 2) return '1';
        
        if(k <= f[n-2]) return div(n-2, k);
        return div(n-1, k-f[n-2]);
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        fibo();
        int t = sc.nextInt();
        while(t-- > 0)
        {
            int n = sc.nextInt();
            long k = sc.nextLong();
            
            System.out.println(div(n, k));
        }
    }
    
}
