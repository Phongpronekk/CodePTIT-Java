/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.Scanner;
/**
 *
 * @author admin
 */
public class J04007 {

    /**x
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        String name = sc.nextLine();
        String sex = sc.nextLine();
        String dob = sc.nextLine();
        String add = sc.nextLine();
        String tax = sc.nextLine();
        String date = sc.nextLine();
        
        NV nv = new NV(name, sex, dob, add, tax, date);
        
        System.out.println(nv);
    }   
}

class NV
{
    private String name, sex, dob, add, tax, date;
    
    public NV()
    {
        
    }
    
    public NV(String name, String sex, String dob, String add, String tax, String date)
    {
        this.name = name;
        this.sex = sex;
        this.dob = dob;
        this.add = add;
        this.tax = tax;
        this.date = date;
    }
    
    public String getName()
    {
        return name;
    }
    public String getSex()
    {
        return sex;
    }
    public String getDob()
    {
        return dob;
    }
    public String getAdd()
    {
        return add;
    }
    public String getTax()
    {
        return tax;
    }
    public String getDate()
    {
        return date;
    }
    
    @Override
    public String toString()
    {
        return "00001 " + getName() + " " + getSex() + " " + getDob() + " " + getAdd() + " " + getTax() + " " + getDate();
    }
}
