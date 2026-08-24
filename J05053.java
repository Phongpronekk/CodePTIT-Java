/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.Scanner;
import java.util.Arrays;
/**
 *
 * @author admin
 */
public class J05053 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int n = Integer.parseInt(sc.nextLine());
        DH[] a = new DH[n];
        
        for(int i=0; i<n; i++)
        {
            String name = sc.nextLine();
            String id = sc.nextLine();
            int price = Integer.parseInt(sc.nextLine());
            int qua = Integer.parseInt(sc.nextLine());
            
            a[i] = new DH(name, id, price, qua);
        }
        
        Arrays.sort(a);
        
        for(DH dh : a) System.out.println(dh);
    }   
}

class DH implements Comparable<DH>
{
    private String name, id;
    private int price, qua;
    
    public DH(String name, String id, int price, int qua)
    {
        this.name = name;
        this.id = id;
        this.price = price;
        this.qua = qua;
    }
    
    public int getSTT()
    {
        return Integer.parseInt(id.substring(1, 4));
    }
    public String getSTT2()
    {
        String s = "";
        if(getSTT() >= 10 && getSTT() < 100) s = "0" + getSTT();
        else if(getSTT() < 10) s = "00" + getSTT();
        else s = "" + getSTT();
        return s;
    }
    
    public char getType()
    {
        return id.charAt(4);
    }
    
    public int getSale()
    {
        if(getType() == '1') return (price * qua * 50) / 100;
        if(getType() == '2') return (price * qua * 30) / 100;
        return 0;
    }
    
    public int getFinalPrice()
    {
        return (price * qua) - getSale();
    }
    
    @Override
    public int compareTo(DH other)
    {
        return this.getSTT() - other.getSTT();
    }
    
    @Override
    public String toString()
    {
        return name + " " + id + " " + getSTT2() + " " + getSale() + " " + getFinalPrice();
    }
}