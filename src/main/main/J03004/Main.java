package J03004;
import java.util.Scanner;

class ChuanHoaHoTen03004 {
    public static String chuanHoa(String s) {
        String chuan = s.trim();
        if (chuan.isEmpty()) {
            return "";
        }
        String[] tu = chuan.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < tu.length; i++) {
            if (i > 0) {
                sb.append(' ');
            }
            String t = tu[i].toLowerCase();
            sb.append(Character.toUpperCase(t.charAt(0))).append(t.substring(1));
        }
        return sb.toString();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < t; i++) {
            String s = sc.nextLine();
            System.out.println(ChuanHoaHoTen03004.chuanHoa(s));
        }
    }
}
