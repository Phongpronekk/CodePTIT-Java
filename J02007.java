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
public class J02007 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int tc=1; tc<=t; tc++)
        {
            int n =sc.nextInt();
            int[] a = new int[n];
            for(int i=0; i<n; i++) a[i] = sc.nextInt();
            
            LinkedHashMap<Integer, Integer> m = new LinkedHashMap<>();
            for(int i=0; i<n; i++)
            {
                m.put(a[i], m.getOrDefault(a[i], 0) + 1);
            }
            System.out.println("Test " + tc + ":");
            for(Map.Entry<Integer, Integer> en : m.entrySet())
            {
                System.out.println(en.getKey() + " xuat hien " + en.getValue() + " lan");
            }
        }
    }
    
}
