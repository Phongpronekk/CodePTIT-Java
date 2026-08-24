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
public class J03021 {

    /**
     * @param args the command line arguments
     */
    static String num(String s)
    {
        StringBuilder sb = new StringBuilder();
        for(char ch : s.toCharArray())
        {
            if(ch == 'a' || ch == 'b' || ch == 'c') sb.append("2");
            else if(ch == 'd' || ch == 'e' || ch == 'f') sb.append("3");
            else if(ch == 'g' || ch == 'h' || ch == 'i') sb.append("4");
            else if(ch == 'j' || ch == 'k' || ch == 'l') sb.append("5");
            else if(ch == 'm' || ch == 'n' || ch == 'o') sb.append("6");
            else if(ch == 'p' || ch == 'q' || ch == 'r'|| ch == 's') sb.append("7");
            else if(ch == 't' || ch == 'u' || ch == 'v') sb.append("8");
            else if(ch == 'w' || ch == 'x' || ch == 'y' || ch == 'z') sb.append("9");            
        }
        
        return sb.toString();
    }
    
    static boolean palin(String s)
    {
        int n = s.length();
        for(int i=0; i<n/2; i++)
        {
            if(s.charAt(i) != s.charAt(n-i-1)) return false;
        }
        
        return true;
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0)
        {
            String s = sc.nextLine();
            String low = s.toLowerCase();
            String res = num(low);
            if(palin(res)) System.out.println("YES");
            else System.out.println("NO");
        }
    }
    
}
