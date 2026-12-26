import java.util.HashMap;
import java.util.Scanner;

// Ngoai le tu dinh nghia: chi can ke thua Exception
class HoTenException extends Exception {
    public HoTenException(String thongBao) {
        super(thongBao);
    }
}

public class Main {
    // Tao phan truoc @ (chua co so thu tu), nem ngoai le neu ho ten sai
    static String taoEmail(String hoTen) throws HoTenException {
        String s = hoTen.trim().toLowerCase();
        String[] tu = s.split("\\s+");
        if (!s.matches("[a-z ]+") || tu.length < 2) {
            throw new HoTenException("Ho ten khong hop le");
        }
        String email = tu[tu.length - 1];
        for (int i = 0; i < tu.length - 1; i++) {
            email += tu[i].charAt(0);
        }
        return email;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        HashMap<String, Integer> dem = new HashMap<>(); // email -> so nguoi da dung
        int tong = 0;
        for (int i = 0; i < n; i++) {
            String dong = sc.nextLine();
            try {
                String email = taoEmail(dong);
                int lan = dem.getOrDefault(email, 0) + 1;
                dem.put(email, lan);
                tong++;
                if (lan > 1) email += lan;
                System.out.println(email + "@ptit.edu.vn");
            } catch (HoTenException e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println("So email tao duoc: " + tong);
    }
}
