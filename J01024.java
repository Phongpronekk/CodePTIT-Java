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
public class J01024 {

    /**
     * @param args the command line arguments
     */
    public static boolean triple(String n)
    {
        for(char c : n.toCharArray())
        {
            if(c != '0' && c != '1' && c != '2') return false;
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
            
            if(triple(n)) System.out.println("YES");
            else System.out.println("NO");
        }
    }
    
}
