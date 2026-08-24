/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
/**
 *
 * @author admin
 */
public class J05004 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int n = Integer.parseInt(sc.nextLine());
        List<SV05004> ds = new ArrayList<>();
        
        for(int i=0; i<n; i++)
        {
            String name = sc.nextLine();
            String cla = sc.nextLine();
            String dob = sc.nextLine();
            double gpa = Double.parseDouble(sc.nextLine());
            
            ds.add(new SV05004(name, cla, dob, gpa));
        }
        
        for(SV05004 sv : ds) System.out.println(sv);
    }
}

class SV05004
{
    private String id, name, cla, dob;
    private double gpa;
    private static int cnt = 1;
    
    public SV05004(String name, String cla, String dob, double gpa)
    {
        this.name = name;
        this.cla = cla;
        this.dob = dob;
        this.gpa = gpa;
        this.id = String.format("B20DCCN%03d", cnt++);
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
    
    public String getName()
    {
        String[] part = name.toLowerCase().trim().split("\\s+");               
        StringBuilder sb = new StringBuilder();
        
        for(String word : part)
        {
            if(word.length() > 0) sb.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(" ");
        }
        
        return sb.toString().trim();
    }
    
    @Override
    public String toString()
    {
        return String.format("%s %s %s %s %.2f", id, getName(), cla, getDOB(), gpa);
    }
}
