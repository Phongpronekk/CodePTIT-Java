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
public class J07052 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("THISINH.in"));
        
        ArrayList<TS_J07052> list = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());
        for(int i=0; i<n; i++)
        {
            String id = sc.nextLine().trim();
            String name = sc.nextLine().trim();
            double math = Double.parseDouble(sc.nextLine());
            double phy = Double.parseDouble(sc.nextLine());
            double che = Double.parseDouble(sc.nextLine());
            
            list.add(new TS_J07052(id, name, math, phy, che));
        }
        
        int amo = Integer.parseInt(sc.nextLine());
        
        Collections.sort(list);
        
        double sta = list.get(amo - 1).getSco();
        System.out.println(String.format("%.1f", sta));
        
        for(TS_J07052 ts : list)
        {
            if(ts.getSco() >= sta) System.out.println(ts + "TRUNG TUYEN");
            else System.out.println(ts + "TRUOT");
        }
    }
    
}

class TS_J07052 implements Comparable<TS_J07052>
{
    private String id, name;
    private double math, phy, che;
    
    public TS_J07052(String id, String name, double math, double phy, double che)
    {
        this.id = id;
        this.name = name;
        this.math = math;
        this.phy = phy;
        this.che = che;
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
    
    public double getPrior()
    {
        String area = id.substring(0, 3);
        
        if(area.equals("KV1")) return 0.5;
        if(area.equals("KV2")) return 1.0;
        
        return 2.5;
    }
    
    public double getSco()
    {
        return math * 2 + phy + che + getPrior();
    }
    
    @Override
    public int compareTo(TS_J07052 other)
    {
        if(this.getSco() == other.getSco()) return this.id.compareTo(other.id);
        
        return Double.compare(other.getSco(), this.getSco());
    }
    
    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append(id).append(" ").append(getName());
        
        // --- PRIOR ---
        double pr = getPrior();
        if (pr == (long) pr) 
            sb.append((long) pr);      // bỏ .0
        else 
            sb.append(String.format("%.1f", pr)); 

        sb.append(" ");

        // --- SCORE ---
        double sc = getSco();
        if (sc == (long) sc)
            sb.append((long) sc);      // bỏ .0
        else
            sb.append(String.format("%.1f", sc));
        
        sb.append(" ");
        
        return sb.toString();
    }
}