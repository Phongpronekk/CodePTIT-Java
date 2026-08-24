/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.io.*;
import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
/**
 *
 * @author admin
 */
public class J07051 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        
        int n = Integer.parseInt(sc.nextLine());
        
        ArrayList<KH_J07051> list = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            String id = String.format("KH%02d", i+1);
            String name = sc.nextLine().trim();
            int room = Integer.parseInt(sc.nextLine());
            String in = sc.nextLine().trim();
            String out = sc.nextLine().trim();
            int fee = Integer.parseInt(sc.nextLine());
            
            list.add(new KH_J07051(id, name, room, in, out, fee));
        }
        
        Collections.sort(list);
        
        for(KH_J07051 kh : list) System.out.println(kh);
    }
    
}

class KH_J07051 implements Comparable<KH_J07051>
{
    private String id, name;
    private int room;
    private String in, out;
    private int fee;
    
    public KH_J07051(String id, String name, int room, String in, String out, int fee)
    {
        this.id = id;
        this.name = name;
        this.room = room;
        this.in = getStandD(in);
        this.out = getStandD(out);
        this.fee = fee;
    }
    
    public String getName()
    {
        String[] parts = name.trim().split("\\s+");
        
        StringBuilder sb = new StringBuilder();
        for(String x : parts)
        {
            sb.append(x.substring(0, 1).toUpperCase()).append(x.substring(1).toLowerCase()).append(" ");
            
        }
        
        return sb.toString().trim();
    }
    
    public String getStandD(String d)
    {
        String[] parts = d.trim().split("/");
        String day = String.format("%02d", Integer.parseInt(parts[0]));
        String month = String.format("%02d", Integer.parseInt(parts[1]));
        String year = String.format("%02d", Integer.parseInt(parts[2]));
        
        return day + "/" + month + "/" + year;
    }
    
    public long getDays()
    {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        LocalDate den = LocalDate.parse(in, f);
        LocalDate di = LocalDate.parse(out, f);
        
        return ChronoUnit.DAYS.between(den, di) + 1;
    }
    
    public int getFin()
    {
        if(room < 200) return (int) ((int) 25 * getDays()) + fee;
        if(room < 300) return (int) ((int) 34 * getDays()) + fee;
        if(room < 400) return (int) ((int) 50 * getDays()) + fee;
        
        return (int) ((int) 80 * getDays()) + fee;
    }
    
    @Override
    public int compareTo(KH_J07051 other)
    {
        return Integer.compare(other.getFin(), this.getFin());
    }
    
    @Override
    public String toString()
    {
        return id + " " + getName() + " " + room + " " + getDays() + " " + getFin();
    }
}