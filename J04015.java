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
public class J04015 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        String id = sc.nextLine();
        String name = sc.nextLine();
        int sal = sc.nextInt();
        
        GV gv = new GV(id, name, sal);
        
        System.out.println(gv);
    }   
}

class GV
{
    private String id, name;
    private int sal;
    
    public GV()
    {
        id = "";
        name = "";
        sal = 0;
    }
    
    public GV(String id, String name, int sal)
    {
        this.id = id;
        this.name = name;
        this.sal = sal;
    }
    
    public String getID()
    {
        return id;
    }
    public String getName()
    {
        return name;
    }
    public int getHs()
    {
        return Integer.parseInt(id.substring(2));
    }
    public int getMaj()
    {
        String major = id.substring(0, 2);
        if("HT".equals(major)) return 2000000;
        else if("HP".equals(major)) return 900000;
        else return 500000;
    }
    public int getFinalSal()
    {
        return sal * getHs() + getMaj();
    }
    
    @Override
    public String toString()
    {
        return getID() + " " + getName() + " " + getHs() + " " + getMaj() + " " + getFinalSal();
    }
}
