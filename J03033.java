/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.Scanner;
import java.math.BigInteger;
/**
 *
 * @author admin
 */
public class J03033 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0)
        {
            BigInteger a = sc.nextBigInteger();
            BigInteger b = sc.nextBigInteger();

            if(a.equals(BigInteger.ZERO) || b.equals(BigInteger.ZERO)) System.out.println("0");
            else System.out.println(a.multiply(b).abs().divide(a.gcd(b)));
        }
    }
    
}
