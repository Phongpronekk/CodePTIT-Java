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
public class J01005 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0)
        {
            int n = sc.nextInt();
            double H = sc.nextDouble();
            
            for(int k=1; k<n; k++)
            {
                double h = H * (Math.sqrt((double)k/n));
                System.out.printf("%.6f ", h);
            }
            System.out.println();
        }
        sc.close();
    }
    
}
