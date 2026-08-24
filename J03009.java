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
public class J03009 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0)
        {
            Set<String> set1 = new TreeSet<>(Arrays.asList(sc.nextLine().trim().split("\\s+")));
            Set<String> set2 = new TreeSet<>(Arrays.asList(sc.nextLine().trim().split("\\s+")));

            set1.removeAll(set2);
            System.out.println(String.join(" ", set1));   
        }
    }
    
}
