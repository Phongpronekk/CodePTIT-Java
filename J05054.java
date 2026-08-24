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
public class J05054 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<HS_J05054> list = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            int stt = i;
            String id = String.format("HS%02d", i+1);
            String name = sc.nextLine().trim();
            double sco = Double.parseDouble(sc.nextLine());
            
            list.add(new HS_J05054(stt, id, name, sco));
        }
        
        Collections.sort(list);
        
        int rank = 1;
        list.get(0).setRank(rank);
        
        for(int i=1; i<list.size(); i++)
        {
            if(list.get(i).getSco() == list.get(i-1).getSco())
            {
                list.get(i).setRank(rank);
            }
            else
            {
                rank = i + 1;
                list.get(i).setRank(rank);
            }
        }
        
        Collections.sort(list, Comparator.comparingInt(HS_J05054::getSTT));
        
        for(HS_J05054 hs : list)
        {
            System.out.println(hs);
        }
    }
    
}

class HS_J05054 implements Comparable<HS_J05054>
{
    private int stt;
    private String id, name;
    private double sco;
    private int rank;

    public HS_J05054(int stt, String id, String name, double sco) 
    {
        this.stt = stt;
        this.id = id;
        this.name = name;
        this.sco = sco;
    }
    
    public int getSTT()
    {
        return stt;
    }
    
    public double getSco()
    {
        return sco;
    }
    
    public String getRes()
    {
        if(sco < 5) return "Yeu";
        if(sco < 7) return "Trung Binh";
        if(sco < 9) return "Kha";
        
        return "Gioi";
    }
    
    public void setRank(int r)
    {
        this.rank = r;
    }
    public int getRank()
    {
        return rank;
    }
    
    @Override
    public int compareTo(HS_J05054 other)
    {
        return Double.compare(other.sco, this.sco);
    }
    
    @Override
    public String toString()
    {
        return id + " " + name + " " + String.format("%.1f", sco) + " " + getRes() + " " + getRank();
    }
}
//3
//Tran Minh Hieu
//5.9
//Nguyen Bao Trung
//8.6
//Le Hong Ha
//9.2