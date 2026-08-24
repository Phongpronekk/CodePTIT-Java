/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.*;
/**
 *
 * @author admin
 */
public class J02008 {

    /**
     * @param a
     * @param b
     * @return 
     */
    public static long gcd(long a, long b)
    {
        while(b != 0)
        {
            long tmp = a % b;
            a = b;
            b = tmp;
        }
        return a;
    }
    
    public static long lcm(long a, long b)
    {
        return a / gcd(a, b) * b;
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0)
        {
            int n = sc.nextInt();
            long ans = 1;
            for(int i=1; i<=n; i++)
            {
                ans = lcm(ans, i);
            }
            System.out.println(ans);
        }
    }
    
}
