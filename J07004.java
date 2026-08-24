/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.Scanner;
import java.io.*;
import java.util.Map;
import java.util.TreeMap;
/**
 *
 * @author admin
 */
public class J07004 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("DATA.in"));
        
        Map<Integer, Integer> map = new TreeMap<>();
        while(sc.hasNextInt())
        {
            int x = sc.nextInt();
            map.put(x, map.getOrDefault(x, 0) + 1);
        }
        
        for(Map.Entry<Integer, Integer> entry : map.entrySet()) System.out.println(entry.getKey() + " " + entry.getValue());
    }
    
}
