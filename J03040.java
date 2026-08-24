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
public class J03040 {

    /**
     * @param args the command line arguments
     */
    public static boolean check1(String s)
    {
        int n = s.length();
        for(int i=0; i<n-1; i++)
        {
            if(s.charAt(i) >= s.charAt(i+1)) return false;
        }
        
        return true;
    }
    
    public static boolean check2(String s)
    {
        int n = s.length();
        for(int i=0; i<n-1; i++)
        {
            if(s.charAt(i) != s.charAt(i+1)) return false;
        }
        
        return true;
    }
    
    public static boolean check3(String s)
    {
        int n = s.length();
        for(int i=0; i<2; i++)
        {
            if(s.charAt(i) != s.charAt(i+1)) return false;
        }
        for(int i=3; i<n-1; i++)
        {
            if(s.charAt(i) != s.charAt(i+1)) return false;
        }
        
        return true;
    }
    
    public static boolean check4(String s)
    {
        for(char ch : s.toCharArray())
        {
            if(ch != '6' && ch != '8') return false;
        }
        
        return true;
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0)
        {
            String bs = sc.nextLine().trim();
            
            String dig = bs.substring(5);
            StringBuilder sb = new StringBuilder(dig);
            sb.delete(3, 4);
            
            if(check1(sb.toString()) || check2(sb.toString()) || check3(sb.toString()) || check4(sb.toString())) System.out.println("YES");
            else System.out.println("NO");
        }
    }
    
}