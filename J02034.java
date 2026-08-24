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
public class J02034 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int[] a = new int[100];
        
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = sc.nextInt();
        for(int i=0; i<n; i++)
        {
            a[i] = sc.nextInt();
            map.put(a[i], 1);
        }
        Arrays.sort(a, 0, n);
        
        boolean flag = false;
        for(int i=1; i<=a[n-1]; i++)
        {
            if(!map.containsKey(i))
            {
                System.out.println(i);
                flag = true;
            }
        }
        
        if(!flag) System.out.println("Excellent!");
    }
    
}
