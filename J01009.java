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
public class J01009 {

    /**
     * @param args the command line arguments
     */
    static long fact(int n)
    {
        if(n == 0 || n == 1) return 1;
        return n * fact(n-1);
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long sum = 0;
        for(int i=n; i>=1; i--)
        {
            sum += fact(i);
        }
        System.out.println(sum);
    }
    
}
