import java.io.*;
import java.util.*;

class Doi {
    private String ten, truong;

    public Doi(String ten, String truong) {
        this.ten = ten;
        this.truong = truong;
    }

    public String getTen() { return ten; }
    public String getTruong() { return truong; }

    @Override
    public String toString() { return ten + " " + truong; }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("INSTITUTION.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        HashMap<String, String> mp = new HashMap<>(); // ten viet tat -> ten day du
        for (int i = 0; i < n; i++) {
            String s = sc.nextLine().trim();
            int k = s.indexOf(" ");
            mp.put(s.substring(0, k), s.substring(k + 1));
        }

        sc = new Scanner(new File("REGISTER.in"));
        int m = Integer.parseInt(sc.nextLine().trim());
        ArrayList<Doi> ds = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");
            int soDoi = Integer.parseInt(a[1]);
            for (int j = 0; j < soDoi; j++) ds.add(new Doi(sc.nextLine(), mp.get(a[0])));
        }

        ds.sort(Comparator.comparing(Doi::getTruong).thenComparing(Doi::getTen));
        int stt = 1;
        for (Doi x : ds) {
            System.out.println(String.format("team%02d", stt) + " " + x);
            stt++;
        }
    }
}
