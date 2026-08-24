/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.Scanner;
/**
 *
 * @author admin
 */
public class J04012 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        String name = sc.nextLine();
        int sal = Integer.parseInt(sc.nextLine());
        int d = Integer.parseInt(sc.nextLine());
        String maj = sc.nextLine();
        
        NV2 nv = new NV2(name, sal, d, maj);
        
        System.out.println(nv);
    }    
}

class NV2
{
    private String name;
    private int sal, d;
    private String maj;
    
    public NV2(String name, int sal, int d, String maj)
    {
        this.name = name;
        this.sal = sal;
        this.d = d;
        this.maj = maj;
    }
    
    public int getFinalSal()
    {
        return sal * d;
    }
    public int getEx()
    {
        if(d >= 25) return getFinalSal() * 20 / 100;
        if(d >= 22) return getFinalSal() * 10 / 100;
        
        return 0;
    }
    public int getPC()
    {
        if(maj.equals("GD")) return 250000;
        if(maj.equals("PGD")) return 200000;
        if(maj.equals("TP")) return 180000;
        if(maj.equals("NV")) return 150000;
        
        return 0;
    }
    public int getIncome()
    {
        return getFinalSal() + getEx() + getPC();
    }
    
    @Override
    public String toString()
    {
        return "NV01 " + name + " " + getFinalSal() + " " + getEx() + " " + getPC() + " " + getIncome();
    }
}
