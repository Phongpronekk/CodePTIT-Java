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
public class J01018 {

    /**
     * @param n
     * @return 
     */
    public static int sumdig(String n)
    {
        int sum = 0;       
        for(char c : n.toCharArray()) sum += (c - '0');
        
        return sum;
    }
    
    public static boolean dis(char a, char b)
    {
        int x = a - '0';
        int y = b - '0';
        
        return Math.abs(x - y) == 2;
    }
    
    public static boolean check(String n)
    {
        if(sumdig(n) % 10 != 0) return false;
        
        for(int i=0; i<n.length()-1; i++)
        {
            if(!dis(n.charAt(i), n.charAt(i+1))) return false;
        }
        
        return true;
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0)
        {
            String n = sc.next();
            if(check(n)) System.out.println("YES");
            else System.out.println("NO");
        }
    }
    
}
