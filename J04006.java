/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.Scanner;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
/**
 *
 * @author admin
 */
public class J04006 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        String name = sc.nextLine();
        String cla = sc.nextLine();
        String dob = sc.nextLine();
        float gpa = sc.nextFloat();
        
        SV sv = new SV(name, cla, dob, gpa);
        
        System.out.println(sv);
        System.out.println(Locale.getDefault());
    }   
}

class SV
{
    private String name, cla, dob;
    private float gpa;
    
    public SV()
    {
        name = "";
        cla = "";
        dob = "";
        gpa = 0f;
    }
    
    public SV(String name, String cla, String dob, float gpa)
    {
        this.name = name;
        this.cla = cla;
        this.dob = dob;
        this.gpa = gpa;
    }
    
    public String getName()
    {
        return name;
    }
    public String getCla()
    {
        return cla;
    }
    public String getDob()
    {
        try
        {
            SimpleDateFormat fm = new SimpleDateFormat("dd/MM/yyyy");
            Date date = fm.parse(dob);
            return fm.format(date);
        }
        catch(ParseException e)
        {
            System.out.println(e);
        }
        return "";
    }
    public float getGPA()
    {
        return gpa;
    }
    
    @Override
    public String toString()
    {
        return "B20DCCN001 " + String.format("%s %s %s %.2f", getName(), getCla(), getDob(), getGPA());
    }
}
