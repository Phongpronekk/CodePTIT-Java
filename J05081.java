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
public class J05081 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        sc.nextLine();
        MH[] a = new MH[n];
        for(int i=0; i<n; i++)
        {
            String name = sc.nextLine();
            String unit = sc.nextLine();
            int buy = sc.nextInt();
            int sell = sc.nextInt();
            sc.nextLine();
            
            a[i] = new MH(name, unit, buy, sell);
        }
        
        Arrays.sort(a);
        
        for(MH mh : a) System.out.println(mh);
    }    
}

class MH implements Comparable<MH>
{
    private String ma, name, unit;
    private int buy, sell;
    private static int cnt = 1;
    
    public MH(String name, String unit, int buy, int sell)
    {
        this.name = name;
        this.unit = unit;
        this.buy = buy;
        this.sell = sell;
        
        if(cnt < 10) this.ma = "MH00" + cnt;
        else this.ma = "MH0" + cnt;
        cnt++;
    }
    
    public String getMa()
    {
        return ma;
    }
    
    public int getPf()
    {
        return sell - buy;
    }
    
    @Override
    public int compareTo(MH other)
    {
        if(this.getPf() != other.getPf()) return other.getPf() - this.getPf();
        
        return this.getMa().compareTo(other.getMa());
    }
    
    @Override
    public String toString()
    {
        return getMa() + " " + name + " " + unit + " " + buy + " " + sell + " " + getPf();
    }
}
