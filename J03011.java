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
public class J03011 {

    /**
     * @param args the command line arguments
     */
    static long gcd(long a, long b)
    {
        while(b > 0)
        {
            long tmp = a % b;
            a = b;
            b = tmp;
        }
        return a;
    }
    
    static long modBig(String b, long a)
    {
        long r = 0;
        for(int i=0; i<b.length(); i++)
        {
            r = (r * 10 + (b.charAt(i) - '0')) % a;
        }
        
        return r;
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0)
        {
            long a = Long.parseLong(sc.nextLine());
            String b = sc.nextLine();
            
            if(a == 0 && b.equalsIgnoreCase("0")) System.out.println("0");
            else
            {
                long r = modBig(b, a);
                System.out.println(gcd(a, r));
            }
        }
    }
    
}
