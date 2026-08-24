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
public class J02014 {

    /**
     * @param args the command line arguments
     */
    public static void solve(Scanner sc)
    {
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i=0; i<n; i++) a[i] = sc.nextInt();

        int[] l = new int[n];
        l[0] = a[0];
        for(int i=1; i<n; i++) l[i] = l[i-1] + a[i];

        int[] r = new int[n];
        r[n-1] = a[n-1];
        for(int i=n-2; i>=0; i--) r[i] = r[i+1] + a[i];

        for(int i=0; i<n; i++)
        {
            if(l[i] == r[i])
            {
                System.out.println(i+1);
                return;
            }
        }
        System.out.println(-1);
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0)
        {
            solve(sc);
        }
    }
    
}
