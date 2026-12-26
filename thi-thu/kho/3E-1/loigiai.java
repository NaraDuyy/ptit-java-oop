import java.util.*;

public class Main {
    static long tinh(String op, long a, long b) {
        if (op.equals("+")) return a + b;
        if (op.equals("-")) return a - b;
        if (op.equals("*")) return a * b;
        return a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            String[] a = new String[n];
            for (int i = 0; i < n; i++) a[i] = sc.next();

            // Duyet tu phai sang trai: gap so thi day vao, gap toan tu thi lay 2 so ra tinh
            Stack<Long> st = new Stack<>();
            for (int i = n - 1; i >= 0; i--) {
                if (a[i].equals("+") || a[i].equals("-") || a[i].equals("*") || a[i].equals("/")) {
                    long x = st.pop();
                    long y = st.pop();
                    st.push(tinh(a[i], x, y));
                } else {
                    st.push(Long.parseLong(a[i]));
                }
            }
            System.out.println(st.pop());
        }
    }
}
