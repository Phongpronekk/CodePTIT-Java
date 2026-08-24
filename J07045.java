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
public class J07045 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        ArrayList<LoaiPhong> ds = new ArrayList<>();
        Scanner in = new Scanner(new File("PHONG.in"));
        int n = Integer.parseInt(in.nextLine());
        while(n-->0){
            ds.add(new LoaiPhong(in.nextLine()));
        }
        Collections.sort(ds);
        for(LoaiPhong tmp : ds){
            System.out.println(tmp);
        }
    }
}

class LoaiPhong implements Comparable<LoaiPhong>
{
    private String infor;
    
    public LoaiPhong(String infor)
    {
        this.infor = infor;
    }
    
    public String getName()
    {
        String[] parts = infor.trim().split("\\s+");
        
        return parts[1];
    }
    
    @Override
    public int compareTo(LoaiPhong other)
    {
        return this.getName().compareTo(other.getName());
    }
    
    @Override
    public String toString()
    {
        return infor;
    }
}
