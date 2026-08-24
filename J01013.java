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
public class J01013 {

    /**
     * @param args the command line arguments
     */
    public static final int maxn = (int) 2e6;
    public static int[] spf = new int[maxn+5];
    
    public static void sieve()
    {
        for(int i=2; i*i<=maxn; i++)
        {
            if(spf[i] == 0)
            {
                for(int j=i; j<=maxn; j+=i)
                {
                    if(spf[j] == 0) spf[j] = i;
                }
            }
        }
        
        for(int i=2; i<=maxn; i++)
        {
            if(spf[i] == 0) spf[i] = i;
        }
    }
    
    public static int cal(int n)
    {
        if(spf[n] == 0) return n;
        
        int sum = 0;        
        while(n != 1)
        {
            sum += spf[n];
            n /= spf[n];
        }
        
        return sum;
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        sieve();
        Scanner sc = new Scanner(System.in);
        
        long sum = 0;
        int n = sc.nextInt();
        while(n-- > 0)
        {
            int x = sc.nextInt();
            
            sum += cal(x);
        }
        
        System.out.println(sum);
    }
    
}
