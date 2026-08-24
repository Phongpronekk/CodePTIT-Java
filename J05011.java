/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.*;
import java.time.*;
/**
 *
 * @author admin
 */
public class J05011 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int n = Integer.parseInt(sc.nextLine());
        
        ArrayList<Gamer> list = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            String id = sc.nextLine().trim();
            String name = sc.nextLine().trim();
            String in = sc.nextLine().trim();
            String out = sc.nextLine().trim();
            
            list.add(new Gamer(id, name, in, out));
        }
        
        Collections.sort(list);
        
        for(Gamer gm : list) System.out.println(gm);
    }
    
}

class Gamer implements Comparable<Gamer>
{
    private String id, name, in, out;
    
    public Gamer(String id, String name, String in, String out)
    {
        this.id = id;
        this.name = name;
        this.in = in;
        this.out = out;
    }
    
    public Duration getTimes()
    {
        LocalTime den = LocalTime.parse(in);
        LocalTime di = LocalTime.parse(out);
        
        return Duration.between(den, di);
    }
    
    @Override
    public int compareTo(Gamer other)
    {
        return other.getTimes().compareTo(this.getTimes());
    }
    
    @Override
    public String toString()
    {
        return id + " " + name + " " + getTimes().toHours() + " gio " + (getTimes().toMinutes() % 60) +" phut";
    }
}
//3
//01T
//Nguyen Van An
//09:00
//10:30
//06T
//Hoang Van Nam
//15:30
//18:00
//02I
//Tran Hoa Binh
//09:05
//10:00