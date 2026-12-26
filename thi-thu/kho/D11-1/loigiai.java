import java.util.*;

class ThoiGian {
    private int gio, phut, giay;

    public ThoiGian(int gio, int phut, int giay) {
        this.gio = gio;
        this.phut = phut;
        this.giay = giay;
    }

    public int getTong() { return gio * 3600 + phut * 60 + giay; }

    @Override
    public String toString() { return gio + " " + phut + " " + giay; }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<ThoiGian> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) ds.add(new ThoiGian(sc.nextInt(), sc.nextInt(), sc.nextInt()));
        ds.sort(Comparator.comparing(ThoiGian::getTong));
        for (ThoiGian x : ds) System.out.println(x);
    }
}
