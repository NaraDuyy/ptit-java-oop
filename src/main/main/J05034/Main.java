package J05034;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class SinhVienTT05034 {
    private int stt;
    private String maSV;
    private String hoTen;
    private String lop;
    private String email;
    private String doanhNghiep;

    public SinhVienTT05034(int stt, String maSV, String hoTen, String lop, String email, String doanhNghiep) {
        this.stt = stt;
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.lop = lop;
        this.email = email;
        this.doanhNghiep = doanhNghiep;
    }

    public int getStt() {
        return stt;
    }

    public String getMaSV() {
        return maSV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public String getLop() {
        return lop;
    }

    public String getEmail() {
        return email;
    }

    public String getDoanhNghiep() {
        return doanhNghiep;
    }

    @Override
    public String toString() {
        return String.format("%d %s %s %s %s", stt, maSV, hoTen, lop, email);
    }
}

public class Main {
    private static String docDong(Scanner sc) {
        String s;
        do {
            s = sc.nextLine().trim();
        } while (s.isEmpty());
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(docDong(sc));
        List<SinhVienTT05034> danhSach = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String maSV = docDong(sc);
            String hoTen = docDong(sc);
            String lop = docDong(sc);
            String email = docDong(sc);
            String doanhNghiep = docDong(sc);
            danhSach.add(new SinhVienTT05034(i + 1, maSV, hoTen, lop, email, doanhNghiep));
        }
        int q = Integer.parseInt(docDong(sc));
        for (int i = 0; i < q; i++) {
            String tenDN = docDong(sc);
            List<SinhVienTT05034> ketQua = new ArrayList<>();
            for (SinhVienTT05034 sv : danhSach) {
                if (sv.getDoanhNghiep().equals(tenDN)) {
                    ketQua.add(sv);
                }
            }
            ketQua.sort((a, b) -> a.getHoTen().compareTo(b.getHoTen()));
            for (SinhVienTT05034 sv : ketQua) {
                System.out.println(sv);
            }
        }
    }
}
