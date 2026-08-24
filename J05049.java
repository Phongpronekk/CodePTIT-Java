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
public class J05049 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<SP_J05049> list = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            String id = sc.nextLine().trim();
            double nhap = Double.parseDouble(sc.nextLine());
            
            list.add(new SP_J05049(id, nhap));
        }
        
        char check = sc.nextLine().trim().charAt(0);
        
        ArrayList<SP_J05049> res = new ArrayList<>();
        for(SP_J05049 sp : list)
        {
            if(sp.getID().charAt(0) == check) res.add(sp);
        }
        
        Collections.sort(res);
        
        for(SP_J05049 sp : res)
        {
            System.out.println(sp);
        }
    }
    
}

class SP_J05049 implements Comparable<SP_J05049>
{
    private String id;
    private double nhap;

    public SP_J05049(String id, double nhap) 
    {
        this.id = id;
        this.nhap = nhap;
    }
    
    public String getID()
    {
        return id;
    }
    
    public double getXuat()
    {
        if(id.charAt(0) == 'A') return Math.round((60.0/100) * nhap);
        
        return Math.round((70.0/100) * nhap);
    }
    
    public double getDG()
    {
        if(id.charAt(id.length() - 1) == 'Y') return 110000;
        
        return 135000;
    }
    
    public double getTien()
    {
        return getXuat() * getDG();
    }
    
    public double getTax()
    {
        if(id.charAt(0) == 'A' && id.charAt(id.length() - 1) == 'Y') return (8.0/100) * getTien();
        if(id.charAt(0) == 'A' && id.charAt(id.length() - 1) == 'N') return (11.0/100) * getTien();
        if(id.charAt(0) == 'B' && id.charAt(id.length() - 1) == 'Y') return (17.0/100) * getTien();
        
        return (22.0/100) * getTien();
    }
    
    @Override
    public int compareTo(SP_J05049 other)
    {
        return Double.compare(other.getTax(), this.getTax());
    }
    
    @Override
    public String toString()
    {
        return id + " " + String.format("%.0f %.0f %.0f %.0f %.0f", nhap, getXuat(), getDG(), getTien(), getTax());
    }
}
//3
//A001Y
//1000
//B012N
//2500
//B003Y
//4582
//B