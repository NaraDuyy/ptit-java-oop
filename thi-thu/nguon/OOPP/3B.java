import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());
        while (t-- > 0) {
            String s = sc.nextLine();
            Stack<Integer> st = new Stack<>(); // cac dau mo chua duoc dong
            StringBuilder kq = new StringBuilder();
            int dem = 0;
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == '(') {
                    dem++;
                    st.push(dem);
                    kq.append(dem).append(" ");
                } else if (s.charAt(i) == ')') {
                    kq.append(st.pop()).append(" ");
                }
            }
            System.out.println(kq);
        }
    }
}
