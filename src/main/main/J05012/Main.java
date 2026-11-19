package J05012;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class HoaDon05012 {
    private String code;
    private String name;
    private int quantity;
    private long unitPrice;
    private long discount;

    public HoaDon05012(String code, String name, int quantity, long unitPrice, long discount) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.discount = discount;
    }

    public long getTotal() {
        return unitPrice * quantity - discount;
    }

    @Override
    public String toString() {
        return String.format("%s %s %d %d %d %d", code, name, quantity, unitPrice, discount, getTotal());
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
        List<HoaDon05012> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String code = nextNonEmpty(sc);
            String name = nextNonEmpty(sc);
            int quantity = Integer.parseInt(nextNonEmpty(sc));
            long unitPrice = Long.parseLong(nextNonEmpty(sc));
            long discount = Long.parseLong(nextNonEmpty(sc));
            list.add(new HoaDon05012(code, name, quantity, unitPrice, discount));
        }
        list.sort((a, b) -> Long.compare(b.getTotal(), a.getTotal()));
        for (HoaDon05012 hd : list) {
            System.out.println(hd);
        }
    }
}
