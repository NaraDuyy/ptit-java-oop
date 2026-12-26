import java.util.*;

class Doi {
    private String ten, truong;

    public Doi(String ten, String truong) {
        this.ten = ten;
        this.truong = truong;
    }

    @Override
    public String toString() { return ten + " " + truong; }
}

class ThiSinh {
    private String ma, ten;
    private Doi doi;

    public ThiSinh(String ma, String ten, Doi doi) {
        this.ma = ma;
        this.ten = ten;
        this.doi = doi;
    }

    public String getTen() { return ten; }

    @Override
    public String toString() { return ma + " " + ten + " " + doi; }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        HashMap<String, Doi> mp = new HashMap<>();
        for (int i = 1; i <= n; i++) mp.put(String.format("Team%02d", i), new Doi(sc.nextLine(), sc.nextLine()));

        int m = Integer.parseInt(sc.nextLine().trim());
        ArrayList<ThiSinh> ds = new ArrayList<>();
        for (int i = 1; i <= m; i++) {
            String ten = sc.nextLine();
            String maDoi = sc.nextLine().trim();
            ds.add(new ThiSinh(String.format("C%03d", i), ten, mp.get(maDoi)));
        }
        ds.sort(Comparator.comparing(ThiSinh::getTen));
        for (ThiSinh x : ds) System.out.println(x);
    }
}
