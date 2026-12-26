import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class MatHang {
    private String ma, ten, donVi;
    private long giaMua, giaBan;

    public MatHang(String ma, String ten, String donVi, long giaMua, long giaBan) {
        this.ma = ma;
        this.ten = ten;
        this.donVi = donVi;
        this.giaMua = giaMua;
        this.giaBan = giaBan;
    }

    public void capNhatGia(long giaMua, long giaBan) {
        this.giaMua = giaMua;
        this.giaBan = giaBan;
    }

    public String getMa() {
        return ma;
    }

    public long getLoiNhuan() {
        return giaBan - giaMua;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + donVi + " " + giaMua + " " + giaBan + " " + getLoiNhuan();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = Integer.parseInt(sc.nextLine().trim());
        // khoa la ten viet thuong, de so sanh khong phan biet hoa thuong
        HashMap<String, MatHang> map = new HashMap<>();
        for (int i = 0; i < m; i++) {
            String ten = sc.nextLine().trim();
            String donVi = sc.nextLine().trim();
            long giaMua = Long.parseLong(sc.nextLine().trim());
            long giaBan = Long.parseLong(sc.nextLine().trim());

            String khoa = ten.toLowerCase();
            if (map.containsKey(khoa)) {
                map.get(khoa).capNhatGia(giaMua, giaBan);
            } else {
                String ma = String.format("MH%03d", map.size() + 1);
                map.put(khoa, new MatHang(ma, ten, donVi, giaMua, giaBan));
            }
        }

        ArrayList<MatHang> ds = new ArrayList<>(map.values());
        ds.sort(Comparator.comparing(MatHang::getLoiNhuan).reversed().thenComparing(MatHang::getMa));
        long tong = 0;
        for (MatHang mh : ds) {
            System.out.println(mh);
            tong += mh.getLoiNhuan();
        }
        System.out.println("Tong loi nhuan: " + tong);
    }
}
