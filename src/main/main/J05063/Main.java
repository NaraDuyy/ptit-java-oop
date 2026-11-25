package J05063;

import java.math.BigInteger;
import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeMap;

class DaThuc {
    private final TreeMap<Integer, BigInteger> heSo = new TreeMap<>(Comparator.reverseOrder());

    public DaThuc(String s) {
        for (String hang : s.trim().split("\\s*\\+\\s*")) {
            int viTriX = hang.indexOf('x');
            String chuoiHeSo = hang.substring(0, viTriX).replace("*", "").trim();
            BigInteger he;
            if (chuoiHeSo.isEmpty()) {
                he = BigInteger.ONE;
            } else {
                he = new BigInteger(chuoiHeSo);
            }
            int mu = Integer.parseInt(hang.substring(hang.indexOf('^') + 1).trim());
            heSo.merge(mu, he, BigInteger::add);
        }
    }

    private DaThuc() {
    }

    public DaThuc cong(DaThuc khac) {
        DaThuc kq = new DaThuc();
        kq.heSo.putAll(this.heSo);
        for (var e : khac.heSo.entrySet()) {
            kq.heSo.merge(e.getKey(), e.getValue(), BigInteger::add);
        }
        kq.heSo.values().removeIf(v -> v.signum() == 0);
        return kq;
    }

    @Override
    public String toString() {
        if (heSo.isEmpty()) {
            return "0*x^0";
        }
        StringBuilder sb = new StringBuilder();
        for (var e : heSo.entrySet()) {
            if (sb.length() > 0) {
                sb.append(" + ");
            }
            if (e.getKey() == 0) {
                sb.append(e.getValue()).append("*x^0");
            } else {
                sb.append(e.getValue()).append("x^").append(e.getKey());
            }
        }
        return sb.toString();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while(t-->0){
            DaThuc p = new DaThuc(sc.nextLine());
            DaThuc q = new DaThuc(sc.nextLine());
            DaThuc r = p.cong(q);
            System.out.println(r);
        }
    }
}
