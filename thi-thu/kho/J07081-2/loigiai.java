import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Scanner;

class SinhVien {
    private String ma, hoTen, sdt, email;

    public SinhVien(String ma, String hoTen, String sdt, String email) {
        this.ma = ma;
        this.hoTen = chuanHoa(hoTen);
        this.sdt = sdt;
        this.email = email;
    }

    private String chuanHoa(String s) {
        String kq = "";
        // trim roi tach theo 1 hoac nhieu khoang trong
        for (String tu : s.trim().toLowerCase().split("\\s+")) {
            kq += Character.toUpperCase(tu.charAt(0)) + tu.substring(1) + " ";
        }
        return kq.trim();
    }

    public String getMa() {
        return ma;
    }

    // tu cuoi cung
    public String getTen() {
        return hoTen.substring(hoTen.lastIndexOf(" ") + 1);
    }

    // phan truoc tu cuoi cung
    public String getHoDem() {
        return hoTen.substring(0, hoTen.lastIndexOf(" "));
    }

    @Override
    public String toString() {
        return ma + " " + hoTen + " " + sdt + " " + email;
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<SinhVien> ds = new ArrayList<>();
        HashSet<String> daCo = new HashSet<>(); // cac ma da gap
        int trung = 0;
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String hoTen = sc.nextLine();
            String sdt = sc.nextLine().trim();
            String email = sc.nextLine().trim();
            if (daCo.contains(ma)) {
                trung++;
            } else {
                daCo.add(ma);
                ds.add(new SinhVien(ma, hoTen, sdt, email));
            }
        }

        ds.sort(Comparator.comparing(SinhVien::getTen)
                .thenComparing(SinhVien::getHoDem)
                .thenComparing(SinhVien::getMa));
        for (SinhVien sv : ds) System.out.println(sv);
        System.out.println("Trung ma: " + trung);
    }
}
