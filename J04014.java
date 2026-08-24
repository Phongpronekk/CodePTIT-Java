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
public class J04014 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
               
        int t = sc.nextInt();
        while(t-- > 0)
        {
            int tu1 = sc.nextInt();
            int mau1 = sc.nextInt();
            int tu2 = sc.nextInt();
            int mau2 = sc.nextInt();
            
            PS2 A = new PS2(tu1, mau1);
            PS2 B = new PS2(tu2, mau2);
            
            PS2 A_B = A.add(B);
            PS2 C = A_B.mul(A_B);
            
            PS2 AB = A.mul(B);
            PS2 D = AB.mul(C);
            
            System.out.println(C + " " + D);
        }
    }    
}

class PS2
{
    private int tu, mau;
    
    public PS2(int tu, int mau)
    {
        this.tu = tu;
        this.mau = mau;
    }
    
    public void rutgon()
    {
        int a = tu;
        int b = mau;
        while(b != 0)
        {
            int tmp = a % b;
            a = b;
            b = tmp;
        }
        
        tu = tu / a;
        mau = mau / a;
    }
    
    public PS2 add(PS2 other)
    {
        int tuNew = this.tu * other.mau + this.mau * other.tu;
        int mauNew = this.mau * other.mau;
        
        PS2 res = new PS2(tuNew, mauNew);
        res .rutgon();
        
        return res;
    }
    
    public PS2 mul(PS2 other)
    {
        int tuNew = this.tu * other.tu;
        int mauNew = this.mau * other.mau;
        
        PS2 res = new PS2(tuNew, mauNew);
        res.rutgon();
        
        return res;
    }
    
    @Override
    public String toString()
    {
        return tu + "/" + mau;
    }
}