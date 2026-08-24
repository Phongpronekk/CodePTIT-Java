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
public class J01006 {

    /**
     * @param args the command line arguments
     */
    static long[] f = new long[95];
    static void fibo()
    {
        f[0] = 0;
        f[1] = 1;
        for(int i=2; i<93; i++)
        {
            f[i] = f[i-1] + f[i-2];
        }
        
    }
    
    public static void main(String[] args) {
        try ( Scanner sc = new Scanner(System.in)) {
            fibo();
            int t = sc.nextInt();
            while(t-- > 0)
            {
                int n = sc.nextInt();
                System.out.println(f[n]);
            }
        }
    }
    
}
