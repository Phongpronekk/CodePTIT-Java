/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.*;
/**
 *
 * @author admin
 */
public class J05009 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int n = Integer.parseInt(sc.nextLine());
        
        ArrayList<SV_J05009> list = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            int id = i + 1;
            String name = sc.nextLine().trim();
            String dob = sc.nextLine().trim();
            double m1 = Double.parseDouble(sc.nextLine());
            double m2 = Double.parseDouble(sc.nextLine());
            double m3 = Double.parseDouble(sc.nextLine());
            
            list.add(new SV_J05009(id, name, dob, m1, m2, m3));
        }
        
        double maxx = -1.0;
        for(SV_J05009 sv : list)
        {
            if(sv.getSco() > maxx) maxx = sv.getSco();
        }
        
        ArrayList<SV_J05009> best = new ArrayList<>();
        for(SV_J05009 sv : list)
        {
            if(sv.getSco() == maxx) best.add(sv);
        }
        
        Collections.sort(best);
        
        for(SV_J05009 sv : best) System.out.println(sv);
    }
    
}

class SV_J05009 implements Comparable<SV_J05009>
{
    private int id;
    private String name, dob;
    private double m1, m2, m3;
    
    public SV_J05009(int id, String name, String dob, double m1, double m2, double m3)
    {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }
    
    public double getSco()
    {
        return m1 + m2 + m3;
    }
    
    @Override
    public int compareTo(SV_J05009 other)
    {
        return Integer.compare(this.id, other.id);
    }
    
    @Override
    public String toString()
    {
        return id + " " + name + " " + dob +  " " + getSco();
    }
}
