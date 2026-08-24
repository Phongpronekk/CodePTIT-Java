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
public class J01004 {

    /**
     * @param args the command line arguments
     */
    static boolean isPrime(long n) 
    {
        if (n < 2) return false;
        if (n % 2 == 0 && n > 2) return false;
        for (long i = 3; i * i <= n; i += 2) 
        {
            if (n % i == 0) return false;
        }
        return true;
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0)
        {
            int n = sc.nextInt();
            if(isPrime(n))
            {
                System.out.println("YES");
            }
            else
            {
                System.out.println("NO");
            }
        }
    }
}
