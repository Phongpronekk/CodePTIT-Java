/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.*;
import java.io.*;
/**
 *
 * @author admin
 */
public class J07053 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("XETTUYEN.in"));
        
        ArrayList<TS_J07053> list = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());
        for(int i=0; i<n; i++)
        {
            String id = String.format("PH%02d", i + 1);
            String name = sc.nextLine().trim();
            String dob = sc.nextLine().trim();           
            double lt = Double.parseDouble(sc.nextLine());
            double th = Double.parseDouble(sc.nextLine());
            
            list.add(new TS_J07053(id, name, dob, lt, th));
        }
        
        for(TS_J07053 ts : list) System.out.println(ts);
    }
    
}

class TS_J07053
{
    private String id, name, dob;
    private double lt, th;
    
    public TS_J07053(String id, String name, String dob, double lt, double th)
    {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.lt = lt;
        this.th = th;
    }
    
    public String getName()
    {
        String[] parts = name.trim().split("\\s+");
        
        StringBuilder sb = new StringBuilder();
        for(String word : parts)
        {
            sb.append(word.substring(0, 1).toUpperCase()).append(word.substring(1).toLowerCase()).append(" ");
        }
        
        return sb.toString();
    }
    
    public int getAge()
    {
        String[] parts = dob.trim().split("/");
        
        return 2021 - Integer.parseInt(parts[2]);
    }
    
    public double getSco()
    {
        double ave = (lt + th) / 2.0;
        
        if(lt >= 8 && th >= 8) ave += 1;
        else if(lt >= 7.5 && th >= 7.5) ave += 0.5;
        
        if(ave > 10) return 10;
        
        return Math.round(ave);
    }
    
    public String getRes()
    {
        if(getSco() < 5) return "Truot";
        if(getSco() == 5 || getSco() == 6) return "Trung binh";
        if(getSco() == 7) return "Kha";
        if(getSco() == 8) return "Gioi";
        
        return "Xuat sac";
    }
    
    @Override
    public String toString()
    {
        return id + " " + getName() + getAge() + " " + (long)getSco() + " " + getRes();
    }
}