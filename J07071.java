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
public class J07071 {

    /**
     * @param args the command line arguments
     */
    public static String vt(String name)
    {
        String[] parts = name.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        
        for(String word : parts)
        {
            sb.append(word.substring(0, 1).toUpperCase()).append(".");
        }
        
        String tmp = sb.toString();
        
        return tmp.substring(0, tmp.length() - 1);
    }
    
    public static String getName(String name)
    {
        String[] parts = name.trim().split("\\s+");
        
        return parts[parts.length - 1];
    }
    
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("DANHSACH.in"));
        
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<String> a = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            a.add(sc.nextLine().trim());
        }
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0)
        {
            String s = sc.nextLine().trim();
            int l = s.length();
            
            ArrayList<String> ds = new ArrayList<>();
            
            for(String name : a)
            {
                boolean flag = true;
                for(int i=0; i<l; i++)
                {
                    if(s.charAt(i) == '*') continue;
                    
                    if(s.charAt(i) != vt(name).charAt(i))
                    {
                        flag = false;
                        break;
                    }
                }
                
                if(flag) ds.add(name);
            }
            
            Collections.sort(ds, new Comparator<String>() {
                @Override
                public int compare(String a, String b) {
                    int cmp = getName(a).compareTo(getName(b));
                    if (cmp == 0) {
                        return a.compareTo(b);
                    }
                    return cmp;
                }
            });
            
            for(String x : ds) System.out.println(x);
        }
    }
    
}
