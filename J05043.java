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
public class J05043 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<NV_J05043> list = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            String id = String.format("NV%02d", i+1);
            String name = sc.nextLine().trim();
            String maj = sc.nextLine().trim();
            double sal = Double.parseDouble(sc.nextLine());
            double days = Double.parseDouble(sc.nextLine());
            
            list.add(new NV_J05043(id, name, maj, sal, days));
        }
        
        for(NV_J05043 nv : list) System.out.println(nv);
    }
    
}

class NV_J05043
{
    private String id, name, maj;
    private double sal, days;

    public NV_J05043(String id, String name, String maj, double sal, double days) 
    {
        this.id = id;
        this.name = name;
        this.maj = maj;
        this.sal = sal;
        this.days = days;
    }
    
    public double getPC()
    {
        if(maj.equals("GD")) return 500;
        if(maj.equals("PGD")) return 400;
        if(maj.equals("TP")) return 300;
        if(maj.equals("KT")) return 250;
        
        return 100;
    }
    
    public double getFin()
    {
        return sal * days;
    }
    
    public double getTU()
    {
        if((getPC() + getFin()) * 2.0/3 < 25000) return Math.round(((getPC() + getFin()) * 2.0/3) / 1000.0) * 1000.0;
        
        return 25000;
    }
    
    public double getRem()
    {
        return (getFin() + getPC()) - getTU();
    }
    
    @Override
    public String toString()
    {
        return id + " " + name + " " + String.format("%.0f %.0f %.0f %.0f", getPC(), getFin(), getTU(), getRem());
    }
}
//4
//Tran Thi Yen
//NV
//1000
//24
//Nguyen Van Thanh
//BV
//1000
//30
//Doan Truong An
//TP
//3000
//25
//Le Thanh
//GD
//5000
//28