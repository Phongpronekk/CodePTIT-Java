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
public class J07034 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("MONHOC.in"));
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<MH_J07034> list = new ArrayList<>();
        
        for(int i=0; i<n; i++)
        {
            String id = sc.nextLine();
            String name = sc.nextLine();
            int cou = Integer.parseInt(sc.nextLine());
            
            list.add(new MH_J07034(id, name, cou));
        }
        
        Collections.sort(list);
        
        for(MH_J07034 sv : list) System.out.println(sv);
    }
    
}

class MH_J07034 implements Comparable<MH_J07034>
{
    private String id, name;
    private int cou;
    
    public MH_J07034(String id, String name, int cou)
    {
        this.id = id;
        this.name = name;
        this.cou = cou;
    }
    
    @Override
    public int compareTo(MH_J07034 other)
    {
        return this.name.compareTo(other.name);
    }
    
    @Override
    public String toString()
    {
        return id + " " + name + " " + cou;
    }
}
