package codeptit;
import java.util.*;
import java.io.*;

public class J07022 {

    public static boolean check(String s) 
    {
        if (s == null || s.isEmpty()) return false;
        for (char ch : s.toCharArray()) 
        {
            if (!Character.isDigit(ch) && ch != '-') return false; // nếu cần chấp nhận số âm
        }
        try
        {
            long val = Long.parseLong(s);
            return val >= Integer.MIN_VALUE && val <= Integer.MAX_VALUE;
        } 
        catch(NumberFormatException e) 
        {
            return false;
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        
        List<String> res = new ArrayList<>();
        while (sc.hasNext())
        {
            String token = sc.next();
            if (!check(token)) res.add(token);
        }
        
        Collections.sort(res);

        for(String x : res) System.out.print(x + " ");
    }
}
