/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author admin
 */
public class J05032 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<Person> list = new ArrayList<>();
        for(int i=0; i<n; i++)
        {
            String[] parts = sc.nextLine().trim().split("\\s+");
            
            String name = parts[0];
            String dob = parts[1];
            
            list.add(new Person(name, dob));
        }
        
        Collections.sort(list);
        
        System.out.println(list.get(0));
        System.out.println(list.get(n - 1));
    }
    
}

class Person implements Comparable<Person>
{
    private String name, dob;

    public Person(String name, String dob) 
    {
        this.name = name;
        this.dob = dob;
    }
    
    public LocalDate getDob()
    {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        return LocalDate.parse(dob, f);
    }
    
    @Override
    public int compareTo(Person other)
    {
        return other.getDob().compareTo(this.getDob());
    }
    
    @Override
    public String toString()
    {
        return name;
    }
}
//5
//Nam 01/10/1991
//An 30/12/1990
//Binh 15/08/1993
//Tam 18/09/1990
//Truong 20/09/1990