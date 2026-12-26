import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Stack;

public class Main {
    static Stack<Long> so = new Stack<>();
    static Stack<Character> toanTu = new Stack<>();

    static int uuTien(char c) {
        if (c == '*' || c == '/') return 2;
        if (c == '+' || c == '-') return 1;
        return 0; // dau (
    }

    // Lay 2 so va 1 toan tu tren dinh ra tinh, day ket qua vao lai
    static void tinhMotPhep() {
        char c = toanTu.pop();
        long b = so.pop(); // so lay ra truoc la so dung sau
        long a = so.pop();
        if (c == '+') so.push(a + b);
        else if (c == '-') so.push(a - b);
        else if (c == '*') so.push(a * b);
        else so.push(a / b); // b = 0 thi Java nem ArithmeticException
    }

    static long tinh(String s) {
        so.clear();
        toanTu.clear();
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                long x = 0;
                while (i < s.length() && Character.isDigit(s.charAt(i))) {
                    x = x * 10 + (s.charAt(i) - '0');
                    i++;
                }
                so.push(x);
                continue; // i da o ky tu tiep theo
            }
            if (c == '(') {
                toanTu.push(c);
            } else if (c == ')') {
                while (toanTu.peek() != '(') tinhMotPhep();
                toanTu.pop(); // bo dau (
            } else {
                while (!toanTu.isEmpty() && uuTien(toanTu.peek()) >= uuTien(c)) tinhMotPhep();
                toanTu.push(c);
            }
            i++;
        }
        while (!toanTu.isEmpty()) tinhMotPhep();
        return so.pop();
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("BIEUTHUC.in"));
        int t = Integer.parseInt(sc.nextLine().trim());
        long max = Long.MIN_VALUE;
        for (int i = 0; i < t; i++) {
            String s = sc.nextLine().replaceAll("\\s+", ""); // bo het khoang trong
            try {
                long kq = tinh(s);
                System.out.println(kq);
                max = Math.max(max, kq);
            } catch (ArithmeticException e) {
                System.out.println("Loi chia cho 0");
            }
        }
        sc.close();
        System.out.println("Gia tri lon nhat: " + max);
    }
}
