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
public class J04002 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        double w = sc.nextDouble();
        double h = sc.nextDouble();
        String color = sc.next();
        
        if(w > 0 && h > 0)
        {
            Rect rt = new Rect(w, h, color);
            System.out.println(rt);
        }
        else System.out.println("INVALID");
    } 
}

class Rect
{
    private double w;
    private double h;
    private String color;
    
    public Rect()
    {
        w = 1;
        h = 1;
    }
    
    public Rect(double w, double h, String color)
    {
        this.w = w;
        this.h = h;
        this.color = color;
    }
    
    public String getColor()
    {
        return color.substring(0, 1).toUpperCase() + color.substring(1).toLowerCase();
    }
    
    public double findS()
    {
        return w * h;
    }
    
    public double findP()
    {
        return 2 * (w + h);
    }
    
    @Override
    public String toString()
    {
        return String.format("%d %d %s", (int)findP(), (int)findS(), getColor());
    }
}
