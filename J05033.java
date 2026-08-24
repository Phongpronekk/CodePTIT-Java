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
public class J05033 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        Time[] a = new Time[n];
        for(int i=0; i<n; i++)
        {
            int h = sc.nextInt();
            int m = sc.nextInt();
            int s = sc.nextInt();
            
            a[i] = new Time(h, m, s);
        }
        
        Arrays.sort(a);
        
        for(Time t : a) System.out.println(t);
    }    
}


class Time implements Comparable<Time>
{
    private int h, m, s;
    
    public Time(int h, int m, int s)
    {
        this.h = h;
        this.m = m;
        this.s = s;
    }
        
    @Override
    public int compareTo(Time other)
    {
        if (this.h != other.h) return this.h - other.h;
        if (this.m != other.m) return this.m - other.m;
        return this.s - other.s;
    }
    
    @Override
    public String toString()
    {
        return h + " " + m + " " + s;
    }
}