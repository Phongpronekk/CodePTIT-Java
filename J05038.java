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
public class J05038 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<NV_J05038> list = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            String id = String.format("NV%02d", i+1);
            String name = sc.nextLine().trim();
            double sal = Double.parseDouble(sc.nextLine());
            double days = Double.parseDouble(sc.nextLine());
            String maj = sc.nextLine().trim();
            
            list.add(new NV_J05038(id, name, sal, days, maj));
        }
        
        double sum = 0;
        for(NV_J05038 nv : list)
        {
            sum += nv.getFin();
            System.out.println(nv);
        }
        
        System.out.println("Tong chi phi tien luong: " + String.format("%.0f", sum));
    }
    
}

class NV_J05038
{
    private String id, name;
    private double sal, days;
    private String maj;

    public NV_J05038(String id, String name, double sal, double days, String maj) 
    {
        this.id = id;
        this.name = name;
        this.sal = sal;
        this.days = days;
        this.maj = maj;
    }
    
    public double getSal()
    {
        return sal * days;
    }
    
    public double getExt()
    {
        if(days < 22) return 0;
        if(days < 25) return (10.0/100) * getSal();
        
        return (20.0/100) * getSal();
    }
    
    public double getPC()
    {
        if(maj.equals("GD")) return 250000;
        if(maj.equals("PGD")) return 200000;
        if(maj.equals("TP")) return 180000;
        
        return 150000;
    }
    
    public double getFin()
    {
        return getSal() + getExt() + getPC();
    }
    
    @Override
    public String toString()
    {
        return id + " " + name + " " + String.format("%.0f %.0f %.0f %.0f", getSal(), getExt(), getPC(), getFin());
    }
}
//5
//Cao Van Vu
//50000
//26
//GD
//Bui Thi Trang
//45000
//23
//PGD
//Do Van Truong
//40000
//25
//PGD
//Nguyen Van Cam
//37000
//26
//TP
//Truong Thi Tu Linh
//45000
//22
//NV