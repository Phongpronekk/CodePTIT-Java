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
public class J07037 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("DN.in"));
        
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<DN_J07037> lst = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            String id = sc.nextLine();
            String name = sc.nextLine();
            int amo = Integer.parseInt(sc.nextLine());
            
            lst.add(new DN_J07037(id, name, amo));
        }
        
        Collections.sort(lst);
        
        for(DN_J07037 dn : lst) System.out.println(dn);
    }
}

class DN_J07037 implements Comparable<DN_J07037>
{
    private String id, name;
    private int amo;
    
    public DN_J07037(String id, String name, int amo)
    {
        this.id = id;
        this.name = name;
        this.amo = amo;
    }
    
    @Override
    public int compareTo(DN_J07037 other)
    {
        return this.id.compareTo(other.id);
    }
    
    @Override
    public String toString()
    {
        return id + " " + name + " " + amo;
    }
}
