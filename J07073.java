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
public class J07073 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("MONHOC.in"));
        
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<MH_J07073> list = new ArrayList<>();
        
        for(int i=0; i<n; i++)
        {
            String id = sc.nextLine().trim();
            String name = sc.nextLine().trim();
            int tc = Integer.parseInt(sc.nextLine());
            String lt = sc.nextLine().trim();
            String th = sc.nextLine().trim();
            
            list.add(new MH_J07073(id, name, tc, lt, th));
        }
        
        Collections.sort(list);
        
        for(MH_J07073 mh : list)
        {
            if(mh.getTH().contains(".ptit.edu.vn") || mh.getTH().equals("Truc tuyen")) System.out.println(mh);
        }
    }
    
}

class MH_J07073 implements Comparable<MH_J07073>
{
    private String id, name;
    private int tc;
    private String lt, th;
    
    public MH_J07073(String id, String name, int tc, String lt, String th)
    {
        this.id = id;
        this.name = name;
        this.tc = tc;
        this.lt = lt;
        this.th = th;
    }
    
    public String getTH()
    {
        return th;
    }
    
    @Override
    public int compareTo(MH_J07073 other)
    {
        return this.id.compareTo(other.id);
    }
    
    @Override
    public String toString()
    {
        return id + " " + name + " " + tc + " " + lt + " " + th;
    }
}