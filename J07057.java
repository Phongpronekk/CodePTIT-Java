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
public class J07057 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("THISINH.in"));
        
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<TS_J07057> list = new ArrayList<>();
        
        for(int i=0; i<n; i++)
        {
            String id = String.format("TS%02d", i+1);
            String name = sc.nextLine().trim();
            double sco = Double.parseDouble(sc.nextLine());
            String eth = sc.nextLine().trim();
            int area = Integer.parseInt(sc.nextLine());
            
            list.add(new TS_J07057(id, name, eth, area, sco));
        }
        
        Collections.sort(list);
        
        for(TS_J07057 ts : list) System.out.println(ts);
    }
    
}

class TS_J07057 implements Comparable<TS_J07057>
{
    private String id, name, eth;
    private int area;
    private double sco;
    
    public TS_J07057(String id, String name, String eth, int area, double sco)
    {
        this.id = id;
        this.name = name;
        this.eth = eth;
        this.area = area;
        this.sco = sco;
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
    
    public double getFinSco()
    {
        double tmp = sco;
        
        if(area == 1) tmp += 1.5;
        else if(area == 2) tmp += 1;
        
        if(!eth.equals("Kinh")) tmp += 1.5;
        
        return tmp;
    }
    
    public String getRes()
    {
        if(getFinSco() < 20.5) return "Truot";
        
        return "Do";
    }
    
    @Override
    public int compareTo(TS_J07057 other)
    {
        if(this.getFinSco() == other.getFinSco()) return this.id.compareTo(other.id);
        
        return Double.compare(other.getFinSco(), this.getFinSco());
    }
    
    @Override
    public String toString()
    {
        return id + " " + getName() + String.format("%.1f", getFinSco()) + " " + getRes();
    }
}