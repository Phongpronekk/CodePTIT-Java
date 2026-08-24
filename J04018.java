/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.*;
import java.io.*;

/**
 *
 * @author admin
 */
public class J04018 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0)
        {
            String[] parts = sc.nextLine().trim().split("\\s+");
            
            int a = Integer.parseInt(parts[0]);
            int b = Integer.parseInt(parts[1]);
            int c = Integer.parseInt(parts[2]);
            int d = Integer.parseInt(parts[3]);
            
            Complex A = new Complex(a, b);
            Complex B = new Complex(c, d);
            
            Complex S = Complex.add(A, B);
            
            Complex C = Complex.mul(S, A);
            Complex D = Complex.mul(S, S);
            
            System.out.println(C + ", " + D);
        }
    }
    
}

class Complex
{
    private int re, im;
    
    public Complex(int re, int im)
    {
        this.re = re;
        this.im = im;
    }
    
    public static Complex add(Complex a, Complex b)
    {
        return new Complex(a.re + b.re, a.im + b.im);
    }
    
    public static Complex mul(Complex a, Complex b)
    {
        int r = a.re * b.re - a.im * b.im;
        int i = a.re * b.im + a.im * b.re;
        
        return new Complex(r, i);
    }
    
    @Override
    public String toString()
    {
        if(im >= 0) return re + " + " + im + "i";
        
        return re + " - " + (-im) + "i";
    }
}