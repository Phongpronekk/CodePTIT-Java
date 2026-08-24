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
public class J05022 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<SV_J05022> list = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            String id = sc.nextLine().trim();
            String name = sc.nextLine().trim();
            String cla = sc.nextLine().trim();
            String ema = sc.nextLine().trim();
            
            list.add(new SV_J05022(id, name, cla, ema));
        }
        
        int q = Integer.parseInt(sc.nextLine());
        while(q-- > 0)
        {
            String check = sc.nextLine().trim();
            System.out.println("DANH SACH SINH VIEN LOP " + check + ":");
            
            for(SV_J05022 sv : list)
            {
                if(sv.getCla().equals(check)) System.out.println(sv);
            }
        }
    }
    
}

class SV_J05022
{
    private String id, name, cla, ema;

    public SV_J05022(String id, String name, String cla, String ema) 
    {
        this.id = id;
        this.name = name;
        this.cla = cla;
        this.ema = ema;
    }

    public String getCla() 
    {
        return cla;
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
//1
//D15CQKT02-B