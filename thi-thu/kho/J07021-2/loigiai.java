import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    static String chuanHoa(String s) {
        String kq = "";
        for (String tu : s.trim().toLowerCase().split("\\s+")) {
            kq += tu.substring(0, 1).toUpperCase() + tu.substring(1) + " ";
        }
        return kq.trim();
    }

    // Lay tu cuoi cung
    static String layTen(String hoTen) {
        return hoTen.substring(hoTen.lastIndexOf(" ") + 1);
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        HashMap<String, Integer> dem = new HashMap<>(); // ho ten -> so lan dang ky
        while (sc.hasNextLine()) {
            String dong = sc.nextLine();
            if (dong.trim().equals("END")) break;
            String hoTen = chuanHoa(dong);
            dem.put(hoTen, dem.getOrDefault(hoTen, 0) + 1);
        }
        sc.close();

        ArrayList<String> ds = new ArrayList<>(dem.keySet());
        // theo ten, trung ten thi so sanh ca xau ho ten
        ds.sort((a, b) -> {
            int x = layTen(a).compareTo(layTen(b));
            if (x != 0) return x;
            return a.compareTo(b);
        });

        for (String hoTen : ds) {
            System.out.println(hoTen + ": " + dem.get(hoTen));
        }
    }
}
