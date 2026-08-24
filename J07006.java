/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.Scanner;
import java.io.*;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
/**
 *
 * @author admin
 */
public class J07006 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        // TODO code application logic here
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA.in"));
        ArrayList<Integer> list = (ArrayList<Integer>) ois.readObject();
        ois.close();
        
        Map<Integer, Integer> map = new TreeMap<>();
        for(int x : list) map.put(x, map.getOrDefault(x, 0) + 1);
        
        for(Map.Entry<Integer, Integer> entry : map.entrySet()) System.out.println(entry.getKey() + " " + entry.getValue());
    }
    
}