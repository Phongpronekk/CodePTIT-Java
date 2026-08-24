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
public class J01016 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);       
        String n = sc.nextLine();
        
        int cnt = 0;
        for(char x : n.toCharArray())
        {
            if(x == '4' || x == '7') cnt++;
        }
        
        if(cnt == 4 || cnt == 7) System.out.println("YES");
        else System.out.println("NO");
    }
    
}
