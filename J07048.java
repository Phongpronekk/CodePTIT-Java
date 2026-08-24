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
public class J07048 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("SANPHAM.in"));
        
        ArrayList<SP_J07048> list = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());
        for(int i=0; i<n; i++)
        {
           String id = sc.nextLine();
           String name = sc.nextLine();
           int sold = Integer.parseInt(sc.nextLine());
           int date = Integer.parseInt(sc.nextLine());
           
           list.add(new SP_J07048(id, name, sold, date));
        }
        
        Collections.sort(list);
        
        for(SP_J07048 sp : list) System.out.println(sp);
    }
    
}

class SP_J07048 implements Comparable<SP_J07048>
{
    private String id, name;
    private int sold, date;
    
    public SP_J07048(String id, String name, int sold, int date)
    {
        this.id = id;
        this.name = name;
        this.sold = sold;
        this.date = date;
    }
    
    @Override
    public int compareTo(SP_J07048 other)
    {
        if(other.sold == this.sold) return this.id.compareTo(other.id);
        
        return Integer.compare(other.sold, this.sold);
    }
    
    @Override
    public String toString()
    {
        return id + " " + name + " " + sold + " " + date;
    }
}
