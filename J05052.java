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
public class J05052 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<MH_J05052> list = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            String name = sc.nextLine().trim();
            String id = sc.nextLine().trim();
            double pr = Double.parseDouble(sc.nextLine());
            double amo = Double.parseDouble(sc.nextLine());
            
            list.add(new MH_J05052(name, id, pr, amo));
        }
        
        for(MH_J05052 mh : list)
        {
            System.out.println(mh);
        }
    }
    
}

class MH_J05052
{
    private String name, id;
    private double pr, amo;

    public MH_J05052(String name, String id, double pr, double amo) 
    {
        this.name = name;
        this.id = id;
        this.pr = pr;
        this.amo = amo;
    }
    
    public String getStt()
    {
        return id.substring(1, 4);
    }
    
    public double getPr()
    {
        return pr * amo;
    }
    
    public double getSale()
    {
        if(id.charAt(id.length() - 1) == '1') return (50.0/100) * getPr();
        
        return (30.0/100) * getPr();
    }
    
    public double getFin()
    {
        return getPr() - getSale();
    }
    
    @Override
    public String toString()
    {
        return name + " " + id + " " + getStt() + " " + String.format("%.0f %.0f", getSale(), getFin());
    }
}
//3
//Kaki 2
//K0252
//80000
//15
//Jean 1
//J2011
//200000
//24
//Jean 2
//J0982
//150000
//12