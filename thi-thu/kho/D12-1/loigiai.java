import java.util.*;

class MatHang {
    private String ma, ten, donVi;
    private int mua, ban;

    public MatHang(int stt, String ten, String donVi, int mua, int ban) {
        this.ma = String.format("MH%03d", stt);
        this.ten = ten;
        this.donVi = donVi;
        this.mua = mua;
        this.ban = ban;
    }

    public String getMa() { return ma; }
    public int getLoiNhuan() { return ban - mua; }

    @Override
    public String toString() { return ma + " " + ten + " " + donVi + " " + mua + " " + ban + " " + getLoiNhuan(); }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<MatHang> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            ds.add(new MatHang(i, sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine().trim()), Integer.parseInt(sc.nextLine().trim())));
        }
        ds.sort(Comparator.comparing(MatHang::getLoiNhuan).reversed().thenComparing(MatHang::getMa));
        for (MatHang x : ds) System.out.println(x);
    }
}
