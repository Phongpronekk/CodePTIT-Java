/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.*;
import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
/**
 *
 * @author admin
 */
public class J07046 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("KHACH.in"));
        
        ArrayList<KH_J07046> list = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());
        for(int i=0; i<n; i++)
        {
            String id = String.format("KH%02d", i+1);
            String name = sc.nextLine();
            String id_room = sc.nextLine();
            String ind = sc.nextLine();
            String outd = sc.nextLine();
            
            list.add(new KH_J07046(id, name, id_room, ind, outd));
        }
        
        Collections.sort(list);
        
        for(KH_J07046 kh : list) System.out.println(kh);
    }
    
}

class KH_J07046 implements Comparable<KH_J07046>
{
    private String id, name, id_room, ind, outd;
    
    public KH_J07046(String id, String name, String id_room, String ind, String outd)
    {
        this.id = id;
        this.name = name;
        this.id_room = id_room;
        this.ind = ind;
        this.outd = outd;
    }
    
    public long getDays()
    {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate den = LocalDate.parse(ind, f);
        LocalDate di = LocalDate.parse(outd, f);
        return ChronoUnit.DAYS.between(den, di);
    }
    
    @Override
    public int compareTo(KH_J07046 other)
    {
        return Long.compare(other.getDays(), this.getDays());
    }
    
    @Override
    public String toString()
    {
        return id + " " + name + " " + id_room + " " + getDays();
    }
}
