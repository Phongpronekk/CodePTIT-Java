/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.*;
import java.io.*;
/**
 *
 * @author admin
 */
public class J07029 {

    /**
     * @param args the command line arguments
     */
    public static boolean isPrime(int n)
    {
        if(n < 2) return false;
        
        for(int i=2; i*i<=n; i++)
        {
            if(n % i == 0) return false;
        }
        
        return true;
    }
    
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        // TODO code application logic here
        ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA.in")));
        ArrayList<Integer> list = (ArrayList<Integer>) ois.readObject();
        ois.close();
        
        TreeMap<Integer, Integer> freq = new TreeMap<>();
        for(int x : list)
        {
            if(isPrime(x)) freq.put(x, freq.getOrDefault(x, 0) + 1);
        }
        
        int stop = 0;
        for(Map.Entry<Integer, Integer> e : freq.descendingMap().entrySet())
        {
            System.out.println(e.getKey() + " " + e.getValue());
            stop += 1;
            if(stop == 10) break;
        }
    }
    
}
