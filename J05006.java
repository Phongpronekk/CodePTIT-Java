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
public class J05006 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int n = Integer.parseInt(sc.nextLine());
        
        ArrayList<NV_J05006> list = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            String id = String.format("%05d", i+1);
            String name = sc.nextLine().trim();
            String sex = sc.nextLine().trim();
            String dob = sc.nextLine().trim();
            String add = sc.nextLine().trim();
            String tax = sc.nextLine().trim();
            String date = sc.nextLine().trim();
            
            list.add(new NV_J05006(id, name, sex, dob, add, tax, date));
        }
        
        for(NV_J05006 nv : list) System.out.println(nv);
    }
    
}

class NV_J05006
{
    private String id, name, sex, dob, add, tax, date;
    
    public NV_J05006(String id, String name, String sex, String dob, String add, String tax, String date)
    {
        this.id = id;
        this.name = name;
        this.sex = sex;
        this.dob = dob;
        this.add = add;
        this.tax = tax;
        this.date = date;
    }
    
    @Override
    public String toString()
    {
        return id + " " + name + " " + sex + " " + dob + " " + add + " " + tax + " " + date;
    }
}
//3
//Nguyen Van A
//Nam
//22/10/1982
//Mo Lao-Ha Dong-Ha Noi
//8333012345
//31/12/2013
//Ly Thi B
//Nu
//15/10/1988
//Mo Lao-Ha Dong-Ha Noi
//8333012346
//22/08/2011
//Hoang Thi C
//Nu
//04/02/1981
//Mo Lao-Ha Dong-Ha Noi
//8333012347
//22/08/2011