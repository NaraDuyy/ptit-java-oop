package J04013;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    private static final BigDecimal DIEM_CHUAN = BigDecimal.valueOf(24);

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String maThiSinh = sc.nextLine().trim();
        String hoTen = sc.nextLine().trim();
        BigDecimal diemToan = new BigDecimal(sc.nextLine().trim());
        BigDecimal diemLy = new BigDecimal(sc.nextLine().trim());
        BigDecimal diemHoa = new BigDecimal(sc.nextLine().trim());
        BigDecimal diemUuTien = diemUuTien(maThiSinh);
        BigDecimal tongDiem = diemToan.multiply(BigDecimal.valueOf(2)).add(diemLy).add(diemHoa);
        BigDecimal tongCoUuTien = tongDiem.add(diemUuTien);
        String trangThai;
        if (tongCoUuTien.compareTo(DIEM_CHUAN) >= 0) {
            trangThai = "TRUNG TUYEN";
        } else {
            trangThai = "TRUOT";
        }
        System.out.println(maThiSinh + " " + hoTen + " " + format(diemUuTien) + " " + format(tongDiem) + " " + trangThai);
    }

    private static BigDecimal diemUuTien(String maThiSinh) {
        String khuVuc = maThiSinh.substring(0, 3);
        if (khuVuc.equals("KV1")) {
            return new BigDecimal("0.5");
        }
        if (khuVuc.equals("KV2")) {
            return new BigDecimal("1.0");
        }
        if (khuVuc.equals("KV3")) {
            return new BigDecimal("2.5");
        }
        return BigDecimal.ZERO;
    }

    private static String format(BigDecimal so) {
        return so.stripTrailingZeros().toPlainString();
    }
}
