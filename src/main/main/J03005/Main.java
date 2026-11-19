package J03005;
import java.util.Scanner;

class HoTen03005 {
    private String ho;
    private String tenDem;
    private String ten;

    public HoTen03005(String chuoi) {
        String[] tu = chuoi.trim().split("\\s+");
        this.ho = tu[0].toUpperCase();
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < tu.length; i++) {
            if (i > 1) {
                sb.append(' ');
            }
            sb.append(viet(tu[i]));
        }
        this.tenDem = sb.toString();
    }

    private static String viet(String t) {
        String chu = t.toLowerCase();
        return Character.toUpperCase(chu.charAt(0)) + chu.substring(1);
    }

    public String getHo() {
        return ho;
    }

    public String getTenDem() {
        return tenDem;
    }

    @Override
    public String toString() {
        return tenDem + ", " + ho;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String s = sc.nextLine();
            System.out.println(new HoTen03005(s));
        }
    }
}
