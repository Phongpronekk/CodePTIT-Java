/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
/**
 *
 * @author admin
 */
public class J04020 {

    /**
     * @param args the command line arguments
     * @throws java.io.FileNotFoundException
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            boolean check = false;
            for(int i = 2; i <= 2*Math.sqrt(n); i++){
                Pair<Integer, Integer> p = new Pair<>(i, n-i);
                if(p.isPrime()){
                    System.out.println(p);
                    check = true;
                    break; 
                }
            }
            if(!check) System.out.println(-1);
        }
    }
    public static void main3021798(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        Scanner sc = new Scanner(new File("DATA.in"));
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0)
        {
            int n = Integer.parseInt(sc.nextLine());
            
            boolean check = false;
            for(int i=2; i<=n/2; i++)
            {
                Pair<Integer, Integer> p = new Pair<>(i, n-i);
                if(p.isPrime())
                {
                    System.out.println(p);
                    check = true;
                    break;
                }
            }
            
            if(!check) System.out.println("-1");
        }
    }
}

class Pair<T, U> 
{
    private T first;
    private U second;

    public Pair(T first, U second) 
    {
        this.first = first;
        this.second = second;
    }

    public boolean isPrime() 
    {
        int a = (Integer) first;
        int b = (Integer) second;
        return checkPrime(a) && checkPrime(b);
    }

    private boolean checkPrime(int n) 
    {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) 
        {
            if (n % i == 0) return false;
        }
        return true;
    }

    @Override
    public String toString() 
    {
        return first + " " + second;
    }
}

