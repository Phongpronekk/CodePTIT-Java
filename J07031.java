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
public class J07031 {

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
    
    public static ArrayList<Integer> inpList(String s) throws IOException, ClassNotFoundException
    {
        ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream(s)));
        ArrayList<Integer> list = (ArrayList<Integer>) ois.readObject();
        ois.close();
        return list;
    }
    
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        // TODO code application logic here
        ArrayList<Integer> l1 = inpList("DATA1.in");
        ArrayList<Integer> l2 = inpList("DATA2.in");
        
        Set<Integer> s1 = new TreeSet<>(l1);
        Set<Integer> s2 = new TreeSet<>(l2);
        final int sum = 1000000;
        for(int n : s1)
        {
            if(n * 2 >= sum) break;
            
            int m = sum - n;
            if(isPrime(n) && isPrime(m) && s1.contains(m) && !s2.contains(n) && !s2.contains(m)) System.out.println(n + " " + m);
        }
    }   
}
