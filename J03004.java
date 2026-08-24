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
public class J03004 {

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
            
            for(String x : a)
            {
                String word = Character.toUpperCase(x.charAt(0)) + x.substring(1).toLowerCase();
                sb.append(word).append(" ");
            }
            
            System.out.println(sb.toString().trim());
        }
    }
    
}
