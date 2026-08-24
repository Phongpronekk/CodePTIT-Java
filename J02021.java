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
public class J02021 {

    /**
     * @param args the command line arguments
     */
    static int[][] c = new int[200][200];
    static int[] a = new int[100005];
    static int n, k;
    
    public static int C(int n, int k)
    {
        for(int i=0; i<=n; i++)
        {
            for(int j=0; j<=Math.min(i, k); j++)
            {
                if(i == j || j == 0) c[i][j] = 1;
                else c[i][j] = c[i-1][j-1] + c[i-1][j];
            }
        }
        return c[n][k];
    }
    
    public static void solve()
    {
        for(int i=1; i<=k; i++) System.out.print(a[i]);
        System.out.print(" ");
    }
    
    public static void Try(int i)
    {
        for(int j=a[i-1]+1; j<=n-k+i; j++)
        {
            a[i] = j;
            if(i == k) solve();
            else Try(i+1);
        }
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        a[0] = 0;
        Try(1);
        System.out.println();
        System.out.println("Tong cong co " + C(n, k) + " to hop");
    }
    
}
