import java.io.File;
import java.io.IOException;
import java.util.Scanner;

// K, V la kieu bat ky, luc dung moi chon: Pair<String, Integer>, Pair<Integer, Integer>...
class Pair<K, V> {
    private K first;
    private V second;

    public Pair(K first, V second) {
        this.first = first;
        this.second = second;
    }

    public K getFirst() {
        return first;
    }

    public V getSecond() {
        return second;
    }

    @Override
    public String toString() {
        return first + " " + second;
    }
}

public class Main {
    static boolean laNguyenTo(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // tra ve null neu khong co cap nao
    static Pair<Integer, Integer> timCap(int n) {
        for (int p = 2; p < n - p; p++) {
            if (laNguyenTo(p) && laNguyenTo(n - p)) return new Pair<>(p, n - p);
        }
        return null;
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("DATA.in"));
        int t = sc.nextInt();
        Pair<String, Integer> thang = null;
        while (t-- > 0) {
            Pair<String, Integer> nguoi = new Pair<>(sc.next(), sc.nextInt());
            Pair<Integer, Integer> cap = timCap(nguoi.getSecond());
            if (cap == null) {
                System.out.println(nguoi.getFirst() + " -1");
            } else {
                System.out.println(nguoi.getFirst() + " " + cap);
                // dung dau > nen khi bang nhau se giu nguoi xuat hien truoc
                if (thang == null || nguoi.getSecond() > thang.getSecond()) thang = nguoi;
            }
        }
        sc.close();
        if (thang == null) System.out.println("Thang cuoc: KHONG CO");
        else System.out.println("Thang cuoc: " + thang);
    }
}
