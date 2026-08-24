/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codeptit;
import java.util.Scanner;
import java.io.*;
import java.util.Map;
import java.util.TreeMap;
/**
 *
 * @author admin
 */
public class J07005 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException, FileNotFoundException {
        // TODO code application logic here
        DataInputStream dis = new DataInputStream(new FileInputStream("DATA.IN"));
        int[] dd = new int[1000];
        for (int i = 0; i < 100000; i++) {
            dd[dis.readInt()]++;
        }
        for (int i = 0; i < 1000; i++) {
            if (dd[i] > 0) {
                System.out.println(i + " " + dd[i]);
            }
        }
    }
    
}
