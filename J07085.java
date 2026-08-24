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
public class J07085 {

    /**
     * @param args the command line arguments
     */
    public static ArrayList<String> inpList(String s) throws IOException, ClassNotFoundException
    {
        ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream(s)));
        ArrayList<String> list = (ArrayList<String>) ois.readObject();
        ois.close();
        return list;
    }
    
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        // TODO code application logic here
        ArrayList<String> a = inpList("DATA.in");
        
        for(String x : a)
        {
            int sum = 0;
            StringBuilder sb = new StringBuilder();
            for(char ch : x.toCharArray())
            {
                if(Character.isDigit(ch))
                {
                    sb.append(ch);
                    sum += ch - '0';
                }
            }
            
            String n = sb.toString();
            int i = 0;
            while(n.charAt(i) == '0')
            {
                i++;
            }
            
            System.out.println(n.substring(i) + " " + sum);
        }
    }
    
}
