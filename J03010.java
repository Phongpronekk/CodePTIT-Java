/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
/**
 *
 * @author admin
 */
public class J03010 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<String> email = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            String name = sc.nextLine();
            String[] a = name.trim().split("\\s+");
            StringBuilder sb = new StringBuilder();
            
            sb.append(a[a.length-1].toLowerCase());
            for(int j=0; j<a.length-1; j++)
            {
                sb.append(Character.toString(a[j].charAt(0)).toLowerCase());
            }
            
            email.add(sb.toString().trim());
        }
        
        Map<String, Integer> cnt = new HashMap<>();
        ArrayList<String> res = new ArrayList<>();
        for(String x : email)
        {
            cnt.put(x, cnt.getOrDefault(x, 0) + 1);
            
            if(cnt.get(x) == 1) res.add(x);
            else res.add(x + cnt.get(x));
        }
        
        for(String x : res)
        {
            System.out.println(x + "@ptit.edu.vn");
        }
    }    
}
