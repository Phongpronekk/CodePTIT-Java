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
public class J02022 {

    /**
     * @param args the command line arguments
     */
    static int n;
    static int[] a = new int[100005];
    static int[] vs = new int[100005];
    
    public static void solve()
    {
        for(int i=1; i<n; i++)
        {
            if(Math.abs(a[i] - a[i+1]) == 1) return;
        }
        for(int i=1; i<=n; i++) System.out.print(a[i]);
        System.out.println();
    }
    
    public static void Try(int i)
    {
        for(int j=1; j<=n; j++)
        {
            if(vs[j] == 0)
            {
                a[i] = j;
                vs[j] = 1;
                if(i == n) solve();
                else Try(i+1);
                
                vs[j] = 0;
            }
        }
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0)
        {
            n = sc.nextInt();
        
            Try(1);
            System.out.println();
        }
    }
    
}
