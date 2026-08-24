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
public class J07055 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("BANGDIEM.in"));
        
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<SV_J07055> list = new ArrayList<>();
        
        for(int i=0; i<n; i++)
        {
            String id = String.format("SV%02d", i+1);
            String name = sc.nextLine().trim();
            double lt = Double.parseDouble(sc.nextLine());
            double th = Double.parseDouble(sc.nextLine());
            double thi = Double.parseDouble(sc.nextLine());
            
            list.add(new SV_J07055(id, name, lt, th, thi));
        }
        
        Collections.sort(list);
        
        for(SV_J07055 sv : list) System.out.println(sv);
    }
    
}

class SV_J07055 implements Comparable<SV_J07055>
{
    private String id, name;
    private double lt, th, thi;
    
    public SV_J07055(String id, String name, double lt, double th, double thi)
    {
        this.id = id;
        this.name = name;
        this.lt = lt;
        this.th = th;
        this.thi = thi;
    }
    
    public String getName()
    {
        String[] parts = name.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        
        for(String word : parts)
        {
            sb.append(word.substring(0, 1).toUpperCase()).append(word.substring(1).toLowerCase()).append(" ");
        }
        
        return sb.toString();
    }
    
    public double getSco()
    {
        return lt * (25.0/100) + th * (35.0/100) + thi * (40.0/100);
    }
    
    public String getRes()
    {
        if(getSco() < 5) return "KEM";
        if(getSco()< 6.5) return "TRUNG BINH";
        if(getSco() < 8) return "KHA";
        
        return "GIOI";
    }
    
    @Override
    public int compareTo(SV_J07055 other)
    {
        return Double.compare(other.getSco(), this.getSco());
    }
    
    @Override
    public String toString()
    {
        return id + " " + getName() + String.format("%.2f", getSco()) + " " + getRes();
    }
}
