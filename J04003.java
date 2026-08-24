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
public class J04003 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        long tu = sc.nextLong();
        long mau = sc.nextLong();
        PS p = new PS(tu, mau);
        System.out.println(p);
    }    
}

class PS
{
    private long tu, mau;
    
    public PS()
    {
        tu = 0;
        mau = 1;
    }
    
    public PS(long tu, long mau)
    {
        this.tu = tu;
        this.mau = mau;
    }
    
    public long gcd(long a, long b)
    {
        while(b != 0)
        {
            long tmp = a % b;
            a = b;
            b = tmp;
        }
        return a;
    }
    
    @Override
    public String toString()
    {
        long g = gcd(this.tu, this.mau);
        return tu / g + "/" + mau / g;
    }
}
