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
public class J04010 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0)
        {
            Point[] a = new Point[3];
            for(int i=0; i<3; i++)
            {
                double x = sc.nextDouble();
                double y = sc.nextDouble();
                a[i] = new Point(x, y);
            }
            
            double m = a[0].distance(a[1]);
            double n = a[1].distance(a[2]);
            double p = a[2].distance(a[0]);
            
            if(m + n > p && n + p > m && m + p > n)
            {
                double half = (m+n+p) / 2.0;
                double area = Math.sqrt(half * (half-m) * (half-n) * (half-p));
                double R = (m*n*p) / (4.0 * area);
                double S = Math.PI * R * R;
                
                System.out.printf("%.3f", S);
            }
            else System.out.print("INVALID");
            
            System.out.println();
        }
    }    
}

class Point
{
    private double x, y;
    
    public Point()
    {
        x = 0f;
        y = 0f;
    }
    
    public Point(double x, double y)
    {
        this.x = x;
        this.y = y;
    }
    
    public Point(Point p)
    {
        this.x = p.x;
        this.y = p.y;
    }
    
    public double getX()
    {
        return x;
    }
    public double getY()
    {
        return y;
    }
    
    public double distance(Point secondPoint)
    {
        return Math.sqrt(Math.pow(this.x - secondPoint.x, 2) + Math.pow(this.y - secondPoint.y, 2));
    }
    
    public double distance(Point p1, Point p2)
    {
        return Math.sqrt(Math.pow(p1.x - p2.x, 2) + Math.pow(p1.y - p2.y, 2));
    }
    
    @Override
    public String toString()
    {
        return x + " " + y;
    }
}
