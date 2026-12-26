import java.io.*;
import java.util.*;

public class Main {
    static String chuanHoa(String s) {
        String kq = "";
        for (String x : s.trim().toLowerCase().split("\\s+")) {
            kq += x.substring(0, 1).toUpperCase() + x.substring(1) + " ";
        }
        return kq.trim();
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DATA.in"));
        while (true) {
            String s = sc.nextLine();
            if (s.trim().equals("END")) break;
            System.out.println(chuanHoa(s));
        }
    }
}
