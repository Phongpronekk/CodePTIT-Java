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
public class J03024 {

    /**
     * @param args the command line arguments
     */
    static boolean adv_even(String s)
    {
        if(s.length()% 2 != 0) return false;
        
        int cnt_even = 0;
        int cnt_odd = 0;
        for(char ch : s.toCharArray())
        {
            if((ch - '0') % 2 == 0) cnt_even++;
            else cnt_odd++;
        }
        if(cnt_even <= cnt_odd) return false;
        
        return true;
    }
    
    static boolean adv_odd(String s)
    {
        if(s.length()% 2 == 0) return false;
        
        int cnt_even = 0;
        int cnt_odd = 0;
        for(char ch : s.toCharArray())
        {
            if((ch - '0') % 2 == 0) cnt_even++;
            else cnt_odd++;
        }
        if(cnt_even >= cnt_odd) return false;
        
        return true;
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0)
        {
            String s = sc.nextLine();
            boolean flag = true;
            for(char ch : s.toCharArray())
            {
                if(!Character.isDigit(ch)) flag = false;
            }
            
            if(s.charAt(0) == '0' || !flag) System.out.println("INVALID");
            else
            {
                if(adv_even(s) || adv_odd(s)) System.out.println("YES");
                else System.out.println("NO");
            }
        }
    }
    
}
