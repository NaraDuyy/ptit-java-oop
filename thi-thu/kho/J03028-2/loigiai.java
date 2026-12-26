import java.util.Scanner;

public class Main {
    // Xoay tung ky tu di "buoc" vi tri, qua Z thi quay ve A
    static char xoay(char c, int buoc) {
        return (char) ('A' + (c - 'A' + buoc) % 26);
    }

    // Buoc Rotate: xoay ca xau theo tong gia tri cac ky tu
    static String xoayXau(String s) {
        int tong = 0;
        for (char c : s.toCharArray()) tong += c - 'A';
        StringBuilder kq = new StringBuilder();
        for (char c : s.toCharArray()) kq.append(xoay(c, tong));
        return kq.toString();
    }

    static String maHoa(String s) {
        if (!s.matches("[a-zA-Z]+")) {
            throw new IllegalArgumentException("INVALID");
        }
        s = s.toUpperCase();
        if (s.length() % 2 == 1) s += "X";

        int nua = s.length() / 2;
        String a = xoayXau(s.substring(0, nua));
        String b = xoayXau(s.substring(nua));

        // Buoc Merge
        StringBuilder kq = new StringBuilder();
        for (int i = 0; i < nua; i++) {
            kq.append(xoay(a.charAt(i), b.charAt(i) - 'A'));
        }
        return kq.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int dem = 0;
        while (t-- > 0) {
            String s = sc.next();
            try {
                System.out.println(maHoa(s));
                dem++; // chi chay toi day khi khong co ngoai le
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println("So xau da ma hoa: " + dem);
    }
}
