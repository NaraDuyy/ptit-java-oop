import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Nua dau la cac so chi gom 4 va 5: 4, 5, 44, 45, 54, 55, ...
        ArrayList<String> kq = new ArrayList<>();
        Queue<String> q = new LinkedList<>();
        q.add("4");
        q.add("5");
        while (kq.size() < 10000) {
            String s = q.poll();
            kq.add(s + new StringBuilder(s).reverse());
            q.add(s + "4");
            q.add(s + "5");
        }

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append(kq.get(i)).append(" ");
            System.out.println(sb);
        }
    }
}
