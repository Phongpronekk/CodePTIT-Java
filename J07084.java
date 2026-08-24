package codeptit;

import java.util.*;
import java.text.*;
import java.io.*;
import java.util.concurrent.TimeUnit;

public class J07084 {
    public static void main(String[] args) throws Exception {
        ArrayList<SVOnline> ds = new ArrayList<>();
        Scanner sc = new Scanner(new File("ONLINE.in"));

        int n = Integer.parseInt(sc.nextLine());
        while (n-- > 0) {
            String name = sc.nextLine();
            String st = sc.nextLine();
            String en = sc.nextLine();
            ds.add(new SVOnline(name, st, en));
        }

        Collections.sort(ds);
        for (SVOnline sv : ds)
            System.out.println(sv);
    }
}

class SVOnline implements Comparable<SVOnline> {
    private String name, st, en;

    public SVOnline(String name, String st, String en) {
        this.name = name;
        this.st = st;
        this.en = en;
    }

    public int getTotalTime() {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            Date d1 = sdf.parse(st);
            Date d2 = sdf.parse(en);

            long mili = d2.getTime() - d1.getTime();
            long minu = TimeUnit.MILLISECONDS.toMinutes(mili);
            return (int) minu;
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public int compareTo(SVOnline other) {
        if (this.getTotalTime() != other.getTotalTime())
            return other.getTotalTime() - this.getTotalTime();
        return this.name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return name + " " + getTotalTime();
    }
}
