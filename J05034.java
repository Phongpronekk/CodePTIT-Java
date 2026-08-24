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
public class J05034 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<SV_J05034> list = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            int stt = i+1;
            String id = sc.nextLine().trim();
            String name = sc.nextLine().trim();
            String cla = sc.nextLine().trim();
            String ema = sc.nextLine().trim();
            String com = sc.nextLine().trim();
            
            list.add(new SV_J05034(stt, id, name, cla, ema, com));
        }
        
        int q = Integer.parseInt(sc.nextLine());
        while(q-- > 0)
        {
            String check = sc.nextLine().trim();
            
            ArrayList<SV_J05034> res = new ArrayList<>();
            for(SV_J05034 sv : list)
            {
                if(sv.getCom().equals(check)) res.add(sv);
            }
            
            Collections.sort(res);
        
            for(SV_J05034 sv : res) System.out.println(sv);
        }
    }
    
}

class SV_J05034 implements Comparable<SV_J05034>
{
    private int stt;
    private String id, name, cla, ema, com;

    public SV_J05034(int stt, String id, String name, String cla, String ema, String com) {
        this.stt = stt;
        this.id = id;
        this.name = name;
        this.cla = cla;
        this.ema = ema;
        this.com = com;
    }

    public String getCom() 
    {
        return com;
    }
    
    @Override
    public int compareTo(SV_J05034 other)
    {
        return this.name.compareTo(other.name);
    }
    
    @Override
    public String toString()
    {
        return stt + " " + id + " " + name + " " + cla + " " + ema + " " + com;
    }
}
//6
//B17DCCN016 
//Le Khac Tuan Anh 
//D17HTTT2   
//test1@stu.ptit.edu.vn
//VIETTEL
//B17DCCN107 
//Dao Thanh Dat    
//D17CNPM5   
//test2@stu.ptit.edu.vn
//FPT
//B17DCAT092 
//Cao Danh Huy     
//D17CQAT04-B
//test3@stu.ptit.edu.vn
//FPT
//B17DCCN388 
//Cao Sy Hai Long  
//D17CNPM2   
//test4@stu.ptit.edu.vn
//VNPT
//B17DCCN461 
//Dinh Quang Nghia 
//D17CNPM2   
//test5@stu.ptit.edu.vn
//FPT
//B17DCCN554 
//Bui Xuan Thai    
//D17CNPM1   
//test6@stu.ptit.edu.vn
//GAMELOFT
//1
//FPT