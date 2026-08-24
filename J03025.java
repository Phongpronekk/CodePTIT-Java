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
public class J03025 {

    /**
     * @param args the command line arguments
     */
    static boolean palin(String s)
    {
        int n = s.length();
        int cnt = 0;
        for(int i=0; i<n/2; i++)
        {
            if(s.charAt(i) != s.charAt(n-1-i)) cnt++;
        }
        if(cnt > 1) return false;
        if(cnt == 0) return n%2 == 1;
        
        return true;
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0)
        {
            String s = sc.nextLine();
            if(palin(s)) System.out.println("YES");
            else System.out.println("NO");
        }
    }   
}