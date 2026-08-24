/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.*;
/**
 *
 * @author admin
 */
public class J05042 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<SV_J05042> list = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            String name = sc.nextLine().trim();
            
            String[] parts = sc.nextLine().trim().split("\\s+");
            int cor = Integer.parseInt(parts[0]);
            int sub = Integer.parseInt(parts[1]);
            
            list.add(new SV_J05042(name, cor, sub));
        }
        
        Collections.sort(list);
        
        for(SV_J05042 sv : list) System.out.println(sv);
    }
    
}

class SV_J05042 implements Comparable<SV_J05042>
{
    private String name;
    private int cor, sub;

    public SV_J05042(String name, int cor, int sub) 
    {
        this.name = name;
        this.cor = cor;
        this.sub = sub;
    }
    
    @Override
    public int compareTo(SV_J05042 other)
    {
        if(this.cor == other.cor && this.sub == other.sub) return this.name.compareTo(other.name);
        
        if(this.cor == other.cor) return Integer.compare(this.sub, other.sub);
        
        return Integer.compare(other.cor, this.cor);
    }
    
    @Override
    public String toString()
    {
        return name + " " + cor + " " + sub;
    }
}