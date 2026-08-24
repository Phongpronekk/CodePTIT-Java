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
public class J01008 {

    /**
     * @param args the command line arguments
     */
    static void pt(int n)
    {
        for(int i=2; i*i<=n; i++)
        {
            if(n%i == 0)
            {
                int cnt = 0;
                while(n%i == 0)
                {
                    cnt++;
                    n /= i;
                }
                System.out.print(i + "(" + cnt + ") ");
            }
        }
        if(n > 1) System.out.print(n + "(1)");
        System.out.println();
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=1; i<=t; i++)
        {
            int n = sc.nextInt();
            System.out.print("Test " + i + ": ");
            pt(n);
        }
    }
    
}
