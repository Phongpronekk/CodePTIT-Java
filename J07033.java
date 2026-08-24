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
public class J07033 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<SV_J07033> list = new ArrayList<>();
        
        for(int i=0; i<n; i++)
        {
            String id = sc.nextLine();
            String name = sc.nextLine();
            String cla = sc.nextLine();
            String email = sc.nextLine();
            
            list.add(new SV_J07033(id, name, cla, email));
        }
        
        Collections.sort(list);
        
        for(SV_J07033 sv : list) System.out.println(sv);
    }
}

class SV_J07033 implements Comparable<SV_J07033>
{
    private String id, name, cla, email;
    
    public SV_J07033(String id, String name, String cla, String email)
    {
        this.id = id;
        this.name = name;
        this.cla = cla;
        this.email = email;
    }
    
    public String getName()
    {
        String[] part = name.trim().toLowerCase().split("\\s+");
        StringBuilder sb = new StringBuilder();
        
        for(String word : part)
        {
            sb.append(word.substring(0, 1).toUpperCase()).append(word.substring(1)).append(" ");
        }
        
        return sb.toString().trim();
    }
    
    @Override
    public int compareTo(SV_J07033 other)
    {
        return this.id.compareTo(other.id);
    }
    
    @Override
    public String toString()
    {
        return id + " " + getName() + " " + cla + " " + email;
    }
}
