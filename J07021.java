package codeptit;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class J07021 {

    public static void stand(String name) {
        if (name.equals("END")) return;
        
        String[] parts = name.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();

        for (String word : parts) 
        {
            sb.append(Character.toUpperCase(word.charAt(0)));
            sb.append(word.substring(1).toLowerCase());
            sb.append(" ");
        }

        System.out.println(sb.toString().trim());
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        
        while (sc.hasNextLine()) 
        {
            String name = sc.nextLine().trim();
            if (name.equals("END")) break;
            stand(name);
        }
    }
}
