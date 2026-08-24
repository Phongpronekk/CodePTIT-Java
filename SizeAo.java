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
public class SizeAo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner scSV = new Scanner(new File("SINHVIEN.in"));      
        int n = Integer.parseInt(scSV.nextLine());
        ArrayList<SV_SizeAo> list = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            String id = scSV.nextLine().trim();
            String name = scSV.nextLine().trim();
            String cla = scSV.nextLine().trim();
            String ema = scSV.nextLine().trim();
            String phone = scSV.nextLine().trim();
            String sex = scSV.nextLine().trim();
            
            list.add(new SV_SizeAo(id, name, cla, ema, phone, sex));
        }
        
        Scanner scDK = new Scanner(new File("DANGKY.in"));
        ArrayList<SV_SizeAo> dklist = new ArrayList<>();
        while(scDK.hasNextLine())
        {
            String[] parts = scDK.nextLine().trim().split("\\s+");
            String id = parts[0];
            String size = parts[1];
            for(SV_SizeAo sv : list)
            {
                if(sv.getID().equals(id)) sv.setSize(size);
            }
        }
        
        Scanner scTV = new Scanner(new File("TRUYVAN.in"));
        int q = Integer.parseInt(scTV.nextLine());
        while(q-- > 0)
        {
            String[] parts = scTV.nextLine().trim().split("\\s+");
            String sex = parts[0];
            String size = parts[1];
            
            System.out.println("DANH SACH SINH VIEN " + sex.toUpperCase() + " DANG KY SIZE " + size);
            
            ArrayList<SV_SizeAo> res = new ArrayList<>();
            for(SV_SizeAo sv : list)
            {
                if(sv.getSize() != null && sv.getSex().equals(sex) && sv.getSize().equals(size)) res.add(sv);
            }
            
            Collections.sort(res);
            
            for(SV_SizeAo sv : res)
            {
                System.out.println(sv);
            }
        }
    }
    
}

class SV_SizeAo implements Comparable<SV_SizeAo>
{
    private String id, name, cla, ema, phone, sex, size;

    public SV_SizeAo(String id, String name, String cla, String ema, String phone, String sex) 
    {
        this.id = id;
        this.name = name;
        this.cla = cla;
        this.ema = ema;
        this.phone = phone;
        this.sex = sex;
    }
    
    public String getID()
    {
        return id;
    }
    
    public String getSex()
    {
        return sex;
    }
    
    public void setSize(String si)
    {
        this.size = si;
    }
    public String getSize()
    {
        return size;
    }
    
    @Override
    public int compareTo(SV_SizeAo other)
    {
        return this.id.compareTo(other.id);
    }
    
    @Override
    public String toString()
    {
        return id + " " + name + " " + cla + " " + ema + " " + phone;
    }
}