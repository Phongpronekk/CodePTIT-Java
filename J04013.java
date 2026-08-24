/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.text.DecimalFormat;
import java.util.Scanner;
/**
 *
 * @author admin
 */
public class J04013 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        String id = sc.nextLine();
        String name = sc.nextLine();
        double math = Double.parseDouble(sc.nextLine());
        double phy = Double.parseDouble(sc.nextLine());
        double che = Double.parseDouble(sc.nextLine());
        
        TS2 ts = new TS2(id, name, math, phy, che);
        
        System.out.println(ts);
    }    
}

class TS2
{
    private String id, name;
    private double math, phy, che;
    
    public TS2(String id, String name, double math, double phy, double che)
    {
        this.id = id;
        this.name = name;
        this.math = math;
        this.phy = phy;
        this.che = che;
    }
    
    public double getDiem()
    {
        return math*2 + phy + che;
    }      
    public double getBi()
    {
        String kv = id.substring(0, 3);
        if(kv.equals("KV1")) return 0.5;
        if(kv.equals("KV2")) return 1.0;
        if(kv.equals("KV3")) return 2.5;
        
        return 0f;
    }
    public String getKQ()
    {
        if(getDiem() + getBi() >= 24) return "TRUNG TUYEN";
        return "TRUOT";
    }
    
    @Override
    public String toString()
    {
        DecimalFormat df = new DecimalFormat("0.#");
        return String.format("%s %s %s %s %s", id, name, df.format(getBi()), df.format(getDiem()), getKQ());
    }
}
