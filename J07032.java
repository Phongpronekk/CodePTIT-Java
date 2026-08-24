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
public class J07032 {

    /**
     * @param args the command line arguments
     */
    public static boolean valid(int n)
    {
        String tmp = Integer.toString(n);
        
        if(tmp.length() < 2) return false;
        if(tmp.length() % 2 == 0) return false;
        
        for(char ch : tmp.toCharArray())
        {
            if((ch - '0') % 2 == 0) return false;
        }
        
        return true;
    }
    
    public static boolean palin(int n)
    {
        String tmp = Integer.toString(n);
        StringBuilder sb = new StringBuilder(tmp).reverse();
        return tmp.equals(sb.toString());
    }
    
    public static ArrayList<Integer> inpList(String s) throws IOException, ClassNotFoundException
    {
        ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream(s)));
        ArrayList<Integer> list = (ArrayList<Integer>) ois.readObject();
        ois.close();
        return list;
    }
    
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        // TODO code application logic here
        ArrayList<Integer> l1 = inpList("DATA1.in");
        ArrayList<Integer> l2 = inpList("DATA2.in");
        
        final int MAXV = 1_000_000;
        int[] cnt1 = new int[MAXV + 1];
        int[] cnt2 = new int[MAXV + 1];

        // Đếm các số **thỏa điều kiện** trong từng file
        for (int x : l1) {
            if (x >= 0 && x <= MAXV && valid(x) && palin(x)) cnt1[x]++;
        }
        for (int x : l2) {
            if (x >= 0 && x <= MAXV && valid(x) && palin(x)) cnt2[x]++;
        }

        int printed = 0;
        for (int v = 0; v <= MAXV; v++) {
            if (cnt1[v] > 0 && cnt2[v] > 0) { // xuất hiện ở cả hai file
                System.out.println(v + " " + (cnt1[v] + cnt2[v]));
                printed++;
                if (printed == 10) break;
            }
        }
    }   
}