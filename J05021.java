/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.*;
/**
 *
 * @author admin
 */
public class J05021 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        ArrayList<SV_J05020> list = new ArrayList<>();
        while(sc.hasNextLine())
        {
            String id = sc.nextLine().trim();
            if(id.isEmpty()) break;
            
            String name = sc.nextLine().trim();
            String cla = sc.nextLine().trim();
            String ema = sc.nextLine().trim();
            
            list.add(new SV_J05020(id, name, cla, ema));
        }
        
        Collections.sort(list);
        
        for(SV_J05020 sv : list) System.out.println(sv);
    }
    
}

class SV_J05020 implements Comparable<SV_J05020>
{
    private String id, name, cla, ema;

    public SV_J05020(String id, String name, String cla, String ema) 
    {
        this.id = id;
        this.name = name;
        this.cla = cla;
        this.ema = ema;
    }
    
    @Override
    public int compareTo(SV_J05020 other)
    {
//        if(this.cla.equals(other.cla)) return this.id.compareTo(other.id);
        
        return this.id.compareTo(other.id);
    }

    @Override
    public String toString() 
    {
        return id + " " + name + " " + cla + " " + ema;
    }
}
//4
//B16DCCN011
//Nguyen Trong Duc Anh
//D16CNPM1
//sv1@stu.ptit.edu.vn
//B15DCCN215
//To Ngoc Hieu
//D15CNPM3
//sv2@stu.ptit.edu.vn
//B15DCKT150
//Nguyen Ngoc Son
//D15CQKT02-B
//sv3@stu.ptit.edu.vn
//B15DCKT199
//Nguyen Trong Tung
//D15CQKT03-B
//sv4@stu.ptit.edu.vn