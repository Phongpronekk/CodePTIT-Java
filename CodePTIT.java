/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;

/**
 *
 * @author admin
 */
import java.util.Scanner;

public class CodePTIT {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner in = new Scanner(System.in);
        int t;
        t = in.nextInt();
        while(t-- > 0)
        {
            long n;
            n = in.nextLong();
            long res = ((n+1)*n) / 2;
            System.out.println(res);
        }
    }
    
}
