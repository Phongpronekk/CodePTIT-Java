/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.*;
/**
 *
 * @author admin
 */
public class J03005 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0)
        {
            String s = sc.nextLine();
            String[] a = s.trim().split("\\s+");
            StringBuilder sb = new StringBuilder();
                        
            for(int i=1; i<a.length; i++)
            {
                String word = Character.toUpperCase(a[i].charAt(0)) + a[i].substring(1).toLowerCase();
                if(i != a.length-1) sb.append(word).append(" ");
                else sb.append(word).append(", ");
            }
            sb.append(a[0].toUpperCase());
            
            System.out.println(sb.toString().trim());
        }
    }
}
