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
public class J04022 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        WordSet s1 = new WordSet(in.nextLine());
        WordSet s2 = new WordSet(in.nextLine());
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
    }
}

class WordSet
{
    private TreeSet<String> set;
    
    public WordSet(String s)
    {
        set = new TreeSet<>();

        String[] parts = s.toLowerCase().trim().split("\\s+");
        for(String x : parts) set.add(x);
    }
    
    public WordSet union(WordSet other)
    {
        TreeSet<String> res = new TreeSet<>(this.set);
        res.addAll(other.set);
        
        StringBuilder sb = new StringBuilder();
        for(String x : res) sb.append(x).append(" ");
        
        return new WordSet(sb.toString().trim());
    }
    
    public WordSet intersection(WordSet other)
    {
        TreeSet<String> res = new TreeSet<>();
        
        for(String x : this.set)
        {
            if(other.set.contains(x)) res.add(x);
        }
        
        StringBuilder sb = new StringBuilder();
        for(String x : res) sb.append(x).append(" ");
        
        return new WordSet(sb.toString().trim());
    }
    
    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        
        for(String x : set) sb.append(x).append(" ");
        
        return sb.toString().trim();
    }
}
//Lap trinh huong doi tuong
//Ngon ngu lap trinh C++