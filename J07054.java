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
public class J07054 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("BANGDIEM.in"));
        
        ArrayList<SV_J07054> list = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());
        for(int i=0; i<n; i++)
        {
            String id = String.format("SV%02d", i + 1);
            String name = sc.nextLine().trim();
            double m1 = Double.parseDouble(sc.nextLine());
            double m2 = Double.parseDouble(sc.nextLine());
            double m3 = Double.parseDouble(sc.nextLine());
            
            list.add(new SV_J07054(id, name, m1, m2, m3));
        }
        
        Collections.sort(list);

        int rank = 1;
        list.get(0).setRank(rank);
        
        for(int i=1; i<n; i++)
        {
            if(list.get(i).getSco() == list.get(i - 1).getSco()) list.get(i).setRank(rank);
            else
            {
                rank = i + 1;
                list.get(i).setRank(rank);
            }
        }
        
        for(SV_J07054 sv : list) System.out.println(sv);
    }
    
}

class SV_J07054 implements Comparable<SV_J07054>
{
    private String id, name;
    private double m1, m2, m3;
    private int rank;
    
    public SV_J07054(String id, String name, double m1, double m2, double m3)
    {
        this.id = id;
        this.name = name;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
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
        double res = (m1 * 3 + m2 * 3 + m3 * 2) / 8.0;
        
        return Math.round(res * 100.0) / 100.0;
    }
    
    public void setRank(int r)
    {
        this.rank = r;
    }
    public int getRank()
    {
        return rank;
    }
    
    @Override
    public int compareTo(SV_J07054 other)
    {
        if(this.getSco() == other.getSco()) return this.id.compareTo(other.id);
        
        return Double.compare(other.getSco(), this.getSco());
    }
    
    @Override
    public String toString()
    {
        return id + " " + getName() + String.format("%.2f", getSco()) + " " + getRank();
    }
}
