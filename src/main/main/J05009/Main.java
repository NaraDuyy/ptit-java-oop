package J05009;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class ThiSinh05009 {
    private int id;
    private String name;
    private String birthDate;
    private double mark1;
    private double mark2;
    private double mark3;

    public ThiSinh05009(int id, String name, String birthDate, double mark1, double mark2, double mark3) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    public int getId() {
        return id;
    }

    public double getTotal() {
        return mark1 + mark2 + mark3;
    }

    @Override
    public String toString() {
        return String.format("%d %s %s %.1f", id, name, birthDate, getTotal());
    }
}

public class Main {
    private static String nextNonEmpty(Scanner sc) {
        String line = sc.nextLine().trim();
        while (line.isEmpty()) {
            line = sc.nextLine().trim();
        }
        return line;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(nextNonEmpty(sc));
        List<ThiSinh05009> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String name = nextNonEmpty(sc);
            String birthDate = nextNonEmpty(sc);
            double mark1 = Double.parseDouble(nextNonEmpty(sc));
            double mark2 = Double.parseDouble(nextNonEmpty(sc));
            double mark3 = Double.parseDouble(nextNonEmpty(sc));
            list.add(new ThiSinh05009(i + 1, name, birthDate, mark1, mark2, mark3));
        }
        double max = Double.NEGATIVE_INFINITY;
        for (ThiSinh05009 ts : list) {
            max = Math.max(max, ts.getTotal());
        }
        for (ThiSinh05009 ts : list) {
            if (ts.getTotal() == max) {
                System.out.println(ts);
            }
        }
    }
}
