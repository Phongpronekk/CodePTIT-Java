/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.Scanner;
import java.io.*;
import java.util.Set;
import java.util.TreeSet;
/**
 *
 * @author admin
 */
public class J07007 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("VANBAN.in"));
        
        Set<String> set = new TreeSet<>();
        while(sc.hasNext())
        {
            String word = sc.next().toLowerCase();
            
            set.add(word);
        }
        
        for(String s : set) System.out.println(s);
    }
    
}
