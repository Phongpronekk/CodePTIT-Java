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
public class J07050 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("MATHANG.in"));
        
        ArrayList<MH_J07050> list = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());
        for(int i=0; i<n; i++)
        {
            String id = String.format("MH%02d", i + 1);
            String name = sc.nextLine();
            String type = sc.nextLine();
            double buy = Double.parseDouble(sc.nextLine());
            double sell = Double.parseDouble(sc.nextLine());
            
            list.add(new MH_J07050(id, name, type, buy,sell));
        }
        
        Collections.sort(list);
        
        for(MH_J07050 mh : list) System.out.println(mh);
    }   
}

class MH_J07050 implements Comparable<MH_J07050>
{
    private String id, name, type;
    private double buy, sell;
    
    public MH_J07050(String id, String name, String type, double buy, double sell)
    {
        this.id = id;
        this.name = name;
        this.type = type;
        this.buy = buy;
        this.sell = sell;
    }
    
    public double getPro()
    {
        return sell - buy;
    }
    
    @Override
    public int compareTo(MH_J07050 other)
    {
        return Double.compare(other.getPro(), this.getPro());
    }
    
    @Override
    public String toString()
    {
        return id + " " + name + " " + type + " " + String.format("%.2f", getPro());
    }
}
