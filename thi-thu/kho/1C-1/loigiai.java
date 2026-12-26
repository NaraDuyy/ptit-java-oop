import java.util.*;

class CongNhan {
    private String ma, ten;
    private int phut; // so phut lam viec

    public CongNhan(String ma, String ten, String vao, String ra) {
        this.ma = ma;
        this.ten = ten;
        this.phut = doi(ra) - doi(vao) - 60;
    }

    private int doi(String gio) {
        String[] a = gio.split(":");
        return Integer.parseInt(a[0]) * 60 + Integer.parseInt(a[1]);
    }

    public String getMa() { return ma; }
    public int getPhut() { return phut; }

    @Override
    public String toString() {
        String kq = "THIEU";
        if (phut >= 480) kq = "DU";
        return ma + " " + ten + " " + phut / 60 + " gio " + phut % 60 + " phut " + kq;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<CongNhan> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) ds.add(new CongNhan(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine()));
        ds.sort(Comparator.comparing(CongNhan::getPhut).reversed().thenComparing(CongNhan::getMa));
        for (CongNhan x : ds) System.out.println(x);
    }
}
