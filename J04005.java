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
public class J04005 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        String name = sc.nextLine();
        String dob = sc.nextLine();
        float d1 = sc.nextFloat();
        float d2 = sc.nextFloat();
        float d3 = sc.nextFloat();
        
        TS ts = new TS(name, dob, d1, d2, d3);
        
        System.out.println(ts);
    }    
}

class TS
{
    private String name, dob;
    private float d1, d2, d3;
    
    public TS()
    {
        
    }
    
    public TS(String name, String dob, float d1, float d2, float d3)
    {
        this.name = name;
        this.dob = dob;
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
    }
    
    public String getName()
    {
        return name;
    }
    public String getDob()
    {
        return dob;
    }
    public float getSum()
    {
        return d1 + d2 + d3;
    }
    
    @Override
    public String toString()
    {
        return String.format("%s %s %.1f", getName(), getDob(), getSum());
    }
}
