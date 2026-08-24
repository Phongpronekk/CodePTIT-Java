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
public class J03031 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0)
        {
            String s = sc.nextLine().trim();
            int k = Integer.parseInt(sc.nextLine());
            
            int miss = 0;
            Map<Character, Integer> freq = new HashMap<>();
            for(char ch : s.toCharArray())
            {
                freq.put(ch, freq.getOrDefault(ch, 0) + 1);
            }
            
            for(char i = 'a'; i<='z'; i++)
            {
                if(freq.getOrDefault(i, 0) < 1) miss++;
            }
            
            if(k >= miss) System.out.println("YES");
            else System.out.println("NO");
        }
    }
    
}
