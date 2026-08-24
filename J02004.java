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
public class J02004 {

    /**
     * @param args the command line arguments
     */
    static boolean palin(int[] a)
    {
        int n = a.length;
        for(int i=0; i<n/2; i++)
        {
            if(a[i] != a[n-i-1]) return false;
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
            int[] a = new int[n];
            for(int i=0; i<n; i++)
            {
                a[i] = sc.nextInt();
            }
            
            if(palin(a)) System.out.println("YES");
            else System.out.println("NO");
        }
    }
    
}
