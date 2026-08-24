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
public class J01017 {

    /**
     * @param args the command line arguments
     */
    public static boolean check(String n)
    {
        int l = n.length();
        for(int i=0; i<l-1; i++)
        {
            if(Math.abs((n.charAt(i) - '0') - (n.charAt(i+1) - '0')) > 1) return false;
            if(n.charAt(i) == n.charAt(i+1)) return false;
        }
        
        return true;
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0)
        {
            String n = sc.next();
            if(check(n)) System.out.println("YES");
            else System.out.println("NO");
        }
    }
    
}
