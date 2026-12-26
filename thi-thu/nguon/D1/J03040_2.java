import java.util.Scanner;

public class Main {
    static boolean tangDan(String s) {
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) >= s.charAt(i + 1)) return false;
        }
        return true;
    }

    // Tat ca ky tu trong s deu giong nhau
    static boolean bangNhau(String s) {
        for (char c : s.toCharArray()) {
            if (c != s.charAt(0)) return false;
        }
        return true;
    }

    static String phanLoai(String bien) {
        // \\d la 1 chu so, \\. la dau cham that
        if (!bien.matches("\\d{2}[A-Z]\\d-\\d{3}\\.\\d{2}")) return "SAI DINH DANG";

        String so = bien.substring(5).replace(".", ""); // 5 chu so cuoi
        if (bangNhau(so)) return "NGU QUY";
        if (so.matches("[68]+")) return "LOC PHAT";
        if (tangDan(so)) return "TANG DAN";
        if (bangNhau(so.substring(0, 3)) && bangNhau(so.substring(3))) return "BA HAI";
        return "BINH THUONG";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int dep = 0;
        for (int i = 0; i < n; i++) {
            String loai = phanLoai(sc.next());
            System.out.println(loai);
            if (!loai.equals("SAI DINH DANG") && !loai.equals("BINH THUONG")) dep++;
        }
        System.out.println("So bien dep: " + dep);
    }
}
