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
public class J07008 {

    /**
     * @param args the command line arguments
     */
    public static int n;
    public static int[] a;
    public static int[] inp;
    public static List<String> res;
    
    public static boolean checkInc(List<Integer> arr)
    {
        for(int i=0; i<arr.size()-1; i++)
        {
            if(arr.get(i) >= arr.get(i+1)) return false;
        }
        
        return true;
    }
    
    public static void solve(int k)
    {
        List<Integer> tmp = new ArrayList<>();
        for(int i=1; i<=k; i++)
        {
            tmp.add(inp[a[i]]);
        }   
        
        if(checkInc(tmp))
        {
            StringBuilder sb = new StringBuilder();
            for(int x : tmp) sb.append(x).append(" ");
            
            res.add(sb.toString());
        }
    }
    
    public static void Try(int i, int k)
    {
        for(int j=a[i-1]+1; j<=n-k+i; j++)
        {
            a[i] = j;
            if(i == k) solve(k);
            else Try(i+1, k);
        }
    }
    
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("DAYSO.in"));
        
        n = Integer.parseInt(sc.nextLine());
        
        inp = new int[n+1];
        a = new int[n+1];
        a[0] = 0;
        res = new ArrayList<>();
        
        for(int i=1; i<=n; i++) inp[i] = sc.nextInt();
        
        for(int k=2; k<=n; k++) Try(1, k);
        
        Collections.sort(res);
        for(String s : res) System.out.println(s);
    }
    
}
