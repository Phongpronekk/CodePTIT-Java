import java.io.*;
import java.util.*;

public class J07040 {

    @SuppressWarnings("unchecked")
    public static ArrayList<String> readBinary(String s) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(s));
        ArrayList<String> list = (ArrayList<String>) ois.readObject();
        ois.close();
        return list;
    }

    public static void main(String[] args) throws Exception {

        // --- đọc file nhị phân ---
        ArrayList<String> bin = readBinary("NHIPHAN.in");

        // tách từ và chuyển thành set
        Set<String> inBin = new HashSet<>();
        for(String line : bin){
            String[] words = line.toLowerCase().split("\\s+");
            for(String w : words)
                inBin.add(w);
        }

        // --- đọc văn bản VANBAN.in ---
        Scanner sc = new Scanner(new File("VANBAN.in"));
        LinkedHashSet<String> ans = new LinkedHashSet<>();

        while(sc.hasNextLine()){
            String line = sc.nextLine().toLowerCase();
            String[] words = line.split("\\s+");
            for(String w : words){
                if(inBin.contains(w))
                    ans.add(w);      // giữ thứ tự xuất hiện trong vanban
            }
        }

        sc.close();

        // --- in kết quả ---
        for(String w : ans)
            System.out.println(w);
    }
}
