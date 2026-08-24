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
public class J06009 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner scKH = new Scanner(new File("KH.in"));
        int n = Integer.parseInt(scKH.nextLine());
        ArrayList<KH_J06009> listKH = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            String name = scKH.nextLine().trim();
            String sex = scKH.nextLine().trim();
            String dob = scKH.nextLine().trim();
            String add = scKH.nextLine().trim();
            
            listKH.add(new KH_J06009(name, sex, dob, add));
        }
        
        Scanner scMH = new Scanner(new File("MH.in"));
        int m = Integer.parseInt(scMH.nextLine());
        ArrayList<MH_J06009> listMH = new ArrayList<>();
        for(int i=0; i<m; i++)
        {
            String name = scMH.nextLine().trim();
            String unit = scMH.nextLine().trim();
            int bou = Integer.parseInt(scMH.nextLine());
            int sold = Integer.parseInt(scMH.nextLine());
            
            listMH.add(new MH_J06009(name, unit, bou, sold));
        }
        
        Scanner scHD = new Scanner(new File("HD.in"));
        int k = Integer.parseInt(scHD.nextLine());
        ArrayList<HD_J06009> listHD = new ArrayList<>();
        for(int i=0; i<k; i++)
        {
            String[] parts = scHD.nextLine().trim().split("\\s+");
            String idKH = parts[0];
            String idMH = parts[1];
            int qua = Integer.parseInt(parts[2]);
        
            KH_J06009 kh = null;
            MH_J06009 mh = null;
            
            for(KH_J06009 x : listKH)
            {
                if(x.getID().equals(idKH)) kh = x;
            }
            for(MH_J06009 x : listMH)
            {
                if(x.getID().equals(idMH)) mh = x;
            }
            
            listHD.add(new HD_J06009(kh, mh, qua));
        }
        
        for(HD_J06009 hd : listHD) System.out.println(hd);
    } 
}

class KH_J06009
{
    private String id, name, sex, dob, add;
    private static int cnt = 1;
    
    public KH_J06009(String name, String sex, String dob, String add)
    {
        this.id = String.format("KH%03d", cnt++);
        this.name = name;
        this.sex = sex;
        this.dob = dob;
        this.add = add;
    }
    
    public String getID()
    {
        return id;
    }
    public String getName()
    {
        return name;
    }
    public String getAdd()
    {
        return add;
    }
}

class MH_J06009
{
    private String id, name, unit;
    private int bou, sold;
    private static int cnt = 1;
    
    public MH_J06009(String name, String unit, int bou, int sold)
    {
        this.id = String.format("MH%03d", cnt++);
        this.name = name;
        this.unit = unit;
        this.bou = bou;
        this.sold = sold;
    }
    
    public String getID()
    {
        return id;
    }
    public String getName()
    {
        return name;
    }
    public String getUnit()
    {
        return unit;
    }
    public int getBou()
    {
        return bou;
    }
    public int getSold()
    {
        return sold;
    }
}

class HD_J06009
{
    private String id;
    private KH_J06009 kh;
    private MH_J06009 mh;
    private int qua, total;
    private static int cnt = 1;
    
    public HD_J06009(KH_J06009 kh, MH_J06009 mh, int qua)
    {
        this.id = String.format("HD%03d", cnt++);
        this.kh = kh;
        this.mh = mh;
        this.qua = qua;
        this.total = qua * mh.getSold();
    }
    
    @Override
    public String toString()
    {
        return id + " " + kh.getName() + " " + kh.getAdd() + " " + mh.getName() + " " + mh.getUnit() + " " + mh.getBou() + " " + mh.getSold() + " " + qua + " " + total;
    }
}
