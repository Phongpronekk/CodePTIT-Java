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
public class J07059 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("CATHI.in"));
        
        int n = Integer.parseInt(sc.nextLine());
        
        ArrayList<CT_J07059> list = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            String id = String.format("C%03d", i+1);
            String date = sc.nextLine().trim();
            String time = sc.nextLine().trim();
            String room = sc.nextLine().trim();
            
            list.add(new CT_J07059(id, date, time, room));
        }
        
        Collections.sort(list);
        
        for(CT_J07059 ct : list) System.out.println(ct);
    }
    
}

class CT_J07059 implements Comparable<CT_J07059>
{
    private String id, date, time, room;
    
    public CT_J07059(String id, String date, String time, String room)
    {
        this.id = id;
        this.date = date;
        this.time = time;
        this.room = room;
    }
    
    public LocalDateTime getShift()
    {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        
        return LocalDateTime.parse(date + " " + time, f);
    }
    
    @Override
    public int compareTo(CT_J07059 other)
    {
        if(other.getShift().equals(this.getShift())) return this.id.compareTo(other.id);
        
        return this.getShift().compareTo(other.getShift());
    }
    
    @Override
    public String toString()
    {
        return id + " " + date + " " + time + " " + room;
    }
}

//2
//09/01/2022
//15:30
//70172
//09/01/2022
//10:00
//70279
