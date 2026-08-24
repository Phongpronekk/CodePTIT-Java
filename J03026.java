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
public class J03026 {

    /**
     * @param args the command line arguments
     */
//    public static String diff(String a, String b)
//    {
//        StringBuilder sb = new StringBuilder();
//        for(char ch : a.toCharArray())
//        {
//            if(b.indexOf(ch) == -1) sb.append(ch);
//        }
//        return sb.toString();
//    }
//    
//    public static int subs(String a, String b)
//    {
//        int n = a.length();
//        int m = b.length();
//        
//        if(a.equalsIgnoreCase(b)) return -1;
//        if(diff(a, b).length() == 0) return Math.max(m, n);
//                
//        if(n > m) return diff(a, b).length();
//        return diff(b, a).length();
//    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0)
        {
            String a = sc.nextLine();
            String b = sc.nextLine();
            System.out.println(a.equals(b) ? -1 : Math.max(a.length(), b.length()));
        }        
    }   
}
