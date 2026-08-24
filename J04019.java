/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.*;
import static java.lang.Math.*;
/**
 *
 * @author admin
 */
public class J04019 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- >0){
            Triangle a = new Triangle(Point.nextPoint(sc), Point.nextPoint(sc), Point.nextPoint(sc));
            if(!a.valid()){
                System.out.println("INVALID");
            } else{
                System.out.println(a.getPerimeter());
            }
        }
    }
}

class Point
{
    double x, y;
    
    public Point(double x, double y)
    {
        this.x = x;
        this.y = y;
    }
    
    public static Point nextPoint(Scanner sc)
    {
        double x = sc.nextDouble();
        double y = sc.nextDouble();
        
        return new Point(x, y);
    }
    
    public double distance(Point p)
    {
        return sqrt(pow(this.x - p.x, 2) + pow(this.y - p.y, 2));
    }
}

class Triangle
{
    double ab, ac, bc;
    
    public Triangle(Point a, Point b, Point c)
    {
        this.ab = a.distance(b);
        this.ac = a.distance(c);
        this.bc = b.distance(c);
    }
    
    public boolean valid()
    {
        return (ab + ac > bc && ab + bc > ac && ac + bc > ab);
    }
    
    public String getPerimeter()
    {
        return String.format("%.3f", ab + ac + bc);
    }
}
//3
//0 0 0 5 0 199
//1 1 1 1 1 1
//0 0 0 5 5 0