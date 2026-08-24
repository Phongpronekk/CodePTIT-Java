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
public class J03027 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        String s = sc.nextLine().trim();
        StringBuilder sb = new StringBuilder(s);
        
        int i = 0;
        while(i < sb.length()-1)
        {
            if(sb.charAt(i) == sb.charAt(i+1))
            {
                sb.delete(i, i+2);
                if(i > 0) i--;
            }
            else i++;
        }
        
        if(sb.length() > 0) System.out.println(sb.toString());
        else System.out.println("Empty String");
    }    
}
