/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.Scanner;
import java.io.*;
import java.math.BigInteger;
/**
 *
 * @author admin
 */
public class J07003 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("DATA.in"));
        
        String s = sc.nextLine();
        while(s.length() > 1)
        {
            int len = s.length();
            BigInteger a = new BigInteger(s.substring(0, len/2));
            BigInteger b = new BigInteger(s.substring(len/2));
            
            BigInteger sum = a.add(b);
            s = sum.toString();
            System.out.println(sum.toString());
        }
    }
    
}
