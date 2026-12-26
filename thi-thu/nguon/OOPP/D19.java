import java.util.*;

public class Main {
    static void in(TreeSet<Integer> s) {
        String kq = "";
        for (int x : s) kq += x + " ";
        System.out.println(kq.trim());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        TreeSet<Integer> a = new TreeSet<>(), b = new TreeSet<>();
        for (int i = 0; i < n; i++) a.add(sc.nextInt());
        for (int i = 0; i < m; i++) b.add(sc.nextInt());

        TreeSet<Integer> giao = new TreeSet<>(a);
        giao.retainAll(b);  // giu lai cac so co trong b
        TreeSet<Integer> hieu1 = new TreeSet<>(a);
        hieu1.removeAll(b); // bo cac so co trong b
        TreeSet<Integer> hieu2 = new TreeSet<>(b);
        hieu2.removeAll(a);
        in(giao);
        in(hieu1);
        in(hieu2);
    }
}
