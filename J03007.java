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
public class J03007 {

    /**
     * @param args the command line arguments
     */
    static boolean check(String s)
    {
        if(s.charAt(0) != '8' && !s.endsWith("8")) return false;
        
        int n = s.length();
        for(int i=0; i<n/2; i++)
        {
            if(s.charAt(i) != s.charAt(n-i-1)) return false; 
        }
        
        int sum_dig = 0;
        for(char ch : s.toCharArray()) sum_dig += (ch - '0');
        if(!Integer.toString(sum_dig).endsWith("0")) return false;
        
        return true;
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0)
        {
            String s = sc.nextLine();
            if(check(s)) System.out.println("YES");
            else System.out.println("NO");
        }
    }   
}