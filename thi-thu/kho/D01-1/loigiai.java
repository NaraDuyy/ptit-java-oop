import java.io.*;
import java.util.*;

public class Main {
    // "a = 5" -> 1 bien, "b[10]" -> 10 bien, "c[5][6]" -> 30 bien
    static long soBien(String s) {
        long kq = 1;
        while (s.contains("[")) {
            int i = s.indexOf("["), j = s.indexOf("]");
            kq *= Long.parseLong(s.substring(i + 1, j).trim());
            s = s.substring(j + 1);
        }
        return kq;
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("CODE.cpp"));
        long tong = 0;
        while (sc.hasNextLine()) {
            String s = sc.nextLine().trim();
            int i = -1;
            if (s.startsWith("int ")) i = 0;
            else if (s.startsWith("for") && s.contains("int ")) i = s.indexOf("int ");
            if (i == -1 || !s.contains(";")) continue; // khong phai khai bao, vi du: int main() {
            String khaiBao = s.substring(i + 4, s.indexOf(";"));
            for (String x : khaiBao.split(",")) tong += soBien(x) * 4;
        }
        System.out.println(tong);
    }
}
