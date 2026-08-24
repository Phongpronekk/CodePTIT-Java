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
public class J02106 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int n = Integer.parseInt(sc.nextLine());
        int cnt = 0;
        for(int i=0; i<n; i++)
        {
            int sum = 0;
            
            for(int j=0; j<3; j++)
            {
                int x = sc.nextInt();
                sum += x;
            }
            if(sum >= 2) cnt++;
        }
        
        System.out.println(cnt);
    }
}
