import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());
        while (t-- > 0) {
            String[] a = sc.nextLine().trim().split("\\s+");
            StringBuilder kq = new StringBuilder();
            for (int i = a.length - 1; i >= 0; i--) kq.append(a[i]).append(" ");
            System.out.println(kq.toString().trim());
        }
    }
}
