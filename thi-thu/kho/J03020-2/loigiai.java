import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.TreeMap;

public class Main {
    static boolean thuanNghich(String s) {
        String dao = new StringBuilder(s).reverse().toString();
        return s.equals(dao);
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        // TreeMap: tu -> so lan, cac tu luon theo thu tu tu dien
        TreeMap<String, Integer> dem = new TreeMap<>();
        int dai = 0;
        while (sc.hasNext()) {
            String tu = sc.next().toLowerCase();
            if (thuanNghich(tu)) {
                dem.put(tu, dem.getOrDefault(tu, 0) + 1);
                dai = Math.max(dai, tu.length());
            }
        }
        sc.close();

        if (dem.isEmpty()) {
            System.out.println("Khong co tu thuan nghich");
            return;
        }

        ArrayList<String> ds = new ArrayList<>();
        for (String tu : dem.keySet()) {
            if (tu.length() == dai) ds.add(tu);
        }
        // so lan giam dan, bang nhau thi van giu thu tu tu dien co san
        ds.sort((a, b) -> dem.get(b) - dem.get(a));

        for (String tu : ds) System.out.println(tu + " " + dem.get(tu));
        System.out.println("So tu thuan nghich: " + dem.size());
    }
}
