/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.Scanner;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.io.*;
/**
 *
 * @author admin
 */
public class J07010 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("SV.in"));
        
        int n = Integer.parseInt(sc.nextLine());
        SV5[] a = new SV5[n];
        for(int i=0; i<n; i++)
        {
            String name = sc.nextLine();
            String cla = sc.nextLine();
            String dob = sc.nextLine();
            float gpa = Float.parseFloat(sc.nextLine());
            
            a[i] = new SV5(name, cla, dob, gpa);
        }
        
        for(SV5 sv : a) System.out.println(sv);
    }   
}

class SV5
{
    private String id, name, cla, dob;
    private float gpa;
    private static int cnt = 1;
    
    public SV5()
    {
        name = "";
        cla  = "";
        dob = " ";
        gpa = 0f;
    }
    
    public SV5(String name, String cla, String dob, float gpa)
    {
        this.name = name;
        this.cla = cla;
        this.dob = dob;
        this.gpa = gpa;
        
        if(cnt < 10) this.id = "B20DCCN00" + cnt;
        else this.id = "B20DCCN0" + cnt;
        cnt ++;
    }
    
    public String getID()
    {
        return id;
    }
    public String getDOB()
    {
        try 
        {
            SimpleDateFormat fm = new SimpleDateFormat("dd/MM/yyyy");
            Date date = fm.parse(dob);
            return fm.format(date);
        } 
        catch(ParseException e) 
        {
            System.err.println(e);
        }
        return "";
    }
    
    @Override
    public String toString()
    {
        return String.format("%s %s %s %s %.2f", getID(), this.name, this.cla, getDOB(), this.gpa);
    }
}
