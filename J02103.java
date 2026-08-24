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
public class J02103 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        for(int tc=1; tc<=t; tc++)
        {                      
            int n = sc.nextInt();
            int m = sc.nextInt();
            
            int[][] a = new int[n][m];
            int[][] acv = new int[m][n];
            long[][] res = new long[n][n];
            
            for(int i=0; i<n; i++)
            {
                for(int j=0; j<n; j++) res[i][j] = 0;
            }
            
            for(int i=0; i<n; i++)
            {
                for(int j=0; j<m; j++)
                {
                     a[i][j] = sc.nextInt();
                     acv[j][i] = a[i][j];
                }
            }
            
            System.out.println("Test " + tc + ":");
            
            for(int i=0; i<n; i++)
            {
                for(int j=0; j<n; j++)
                {
                    for(int k=0; k<m; k++) res[i][j] += a[i][k] * acv[k][j];
                }
            }
            
            for(int i=0; i<n; i++)
            {
                for(int j=0; j<n; j++) System.out.print(res[i][j] + " ");
                System.out.println();
            }
        }
    }
    
}
