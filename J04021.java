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
public class J04021 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt(), a[] = new int[n], b[] = new int[m];
        for(int i = 0; i<n; i++) a[i] = sc.nextInt();
        for(int i = 0; i<m; i++) b[i] = sc.nextInt();
        IntSet s1 = new IntSet(a);
        IntSet s2 = new IntSet(b);
        IntSet s3 = s1.union(s2);
        System.out.println(s3);
    }
}

class IntSet
{
    private TreeSet<Integer> set;

    public IntSet(int[] a)
    {
        set = new TreeSet<>();
        for(int x : a) set.add(x);
    }
    
    public IntSet union(IntSet other)
    {
        TreeSet<Integer> res = new TreeSet<>(this.set);
        res.addAll(other.set);
        
        int[] arr = new int[res.size()];
        int idx = 0;
        for(int x : res) arr[idx++] = x;
        
        return new IntSet(arr);
    }
    
    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        
        for(int x : set) sb.append(x).append(" ");
        
        return sb.toString().trim();
    }
}