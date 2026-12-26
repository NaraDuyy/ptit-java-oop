import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int p = sc.nextInt();
        int max = 1000000000 / p; // so can tim la p * m, voi m <= max

        // Cac so nguyen to nho hon p (chi can den can bac hai cua max)
        ArrayList<Integer> nt = new ArrayList<>();
        for (int i = 2; i < p && (long) i * i <= max; i++) {
            boolean ok = true;
            for (int x : nt) {
                if (i % x == 0) {
                    ok = false;
                    break;
                }
            }
            if (ok) nt.add(i);
        }

        if (p == 2) { // moi so chan deu duoc
            System.out.println(k <= max ? 2 * k : 0);
            return;
        }
        int dem = 0;
        for (int m = 1; m <= max; m++) {
            if (m > 1 && m < p) { // m nho hon p thi luon co uoc nguyen to nho hon p
                m = p - 1;
                continue;
            }
            boolean ok = true;
            for (int x : nt) {
                if (m % x == 0) {
                    ok = false;
                    break;
                }
            }
            if (ok) dem++;
            if (dem == k) {
                System.out.println((long) p * m);
                return;
            }
        }
        System.out.println(0);
    }
}
