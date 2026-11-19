package J05010;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class MatHang05010 {
    private int id;
    private String name;
    private String group;
    private double buyPrice;
    private double sellPrice;

    public MatHang05010(int id, String name, String group, double buyPrice, double sellPrice) {
        this.id = id;
        this.name = name;
        this.group = group;
        this.buyPrice = buyPrice;
        this.sellPrice = sellPrice;
    }

    public double getProfit() {
        return sellPrice - buyPrice;
    }

    @Override
    public String toString() {
        return String.format("%d %s %s %.2f", id, name, group, getProfit());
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
        List<MatHang05010> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String name = nextNonEmpty(sc);
            String group = nextNonEmpty(sc);
            double buyPrice = Double.parseDouble(nextNonEmpty(sc));
            double sellPrice = Double.parseDouble(nextNonEmpty(sc));
            list.add(new MatHang05010(i + 1, name, group, buyPrice, sellPrice));
        }
        list.sort((a, b) -> Double.compare(b.getProfit(), a.getProfit()));
        for (MatHang05010 mh : list) {
            System.out.println(mh);
        }
    }
}
