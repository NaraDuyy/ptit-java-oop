import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeMap;

class SinhVien {
    private int stt;
    private String ma, hoTen, lop, email;

    public SinhVien(int stt, String ma, String hoTen, String lop, String email) {
        this.stt = stt;
        this.ma = ma;
        this.hoTen = hoTen;
        this.lop = lop;
        this.email = email;
    }

    public String getMa() {
        return ma;
    }

    public String getLop() {
        return lop;
    }

    @Override
    public String toString() {
        return stt + " " + ma + " " + hoTen + " " + lop + " " + email;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        // ten doanh nghiep -> danh sach sinh vien thuc tap o do
        TreeMap<String, ArrayList<SinhVien>> nhom = new TreeMap<>();
        for (int i = 1; i <= n; i++) {
            String ma = sc.nextLine().trim();
            String hoTen = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String email = sc.nextLine().trim();
            String doanhNghiep = sc.nextLine().trim();

            if (!nhom.containsKey(doanhNghiep)) nhom.put(doanhNghiep, new ArrayList<>());
            nhom.get(doanhNghiep).add(new SinhVien(i, ma, hoTen, lop, email));
        }

        int q = Integer.parseInt(sc.nextLine().trim());
        while (q-- > 0) {
            String ten = sc.nextLine().trim();
            if (!nhom.containsKey(ten)) {
                System.out.println(ten + ": khong co sinh vien");
                continue;
            }
            ArrayList<SinhVien> ds = nhom.get(ten);
            ds.sort(Comparator.comparing(SinhVien::getLop).thenComparing(SinhVien::getMa));
            System.out.println(ten + ": " + ds.size() + " sinh vien");
            for (SinhVien sv : ds) System.out.println(sv);
        }

        // TreeMap duyet ten tang dan, dung dau > nen giu lai ten nho nhat
        String nhieuNhat = "";
        int max = 0;
        for (String ten : nhom.keySet()) {
            if (nhom.get(ten).size() > max) {
                max = nhom.get(ten).size();
                nhieuNhat = ten;
            }
        }
        System.out.println("Nhieu nhat: " + nhieuNhat + " " + max);
    }
}
