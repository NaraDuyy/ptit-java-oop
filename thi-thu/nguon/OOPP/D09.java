import java.io.*;
import java.util.*;

class LoaiPhong implements Comparable<LoaiPhong> {
    private String kyHieu, ten, donGia, phi;

    public LoaiPhong(String s) {
        String[] a = s.trim().split("\\s+");
        kyHieu = a[0];
        ten = a[1];
        donGia = a[2];
        phi = a[3];
    }

    @Override
    public int compareTo(LoaiPhong o) {
        return ten.compareTo(o.ten);
    }

    @Override
    public String toString() { return kyHieu + " " + ten + " " + donGia + " " + phi; }
}

public class Main {
    public static void main(String[] args) throws IOException {
        ArrayList<LoaiPhong> ds = new ArrayList<>();
        Scanner in = new Scanner(new File("PHONG.in"));
        int n = Integer.parseInt(in.nextLine());
        while (n-- > 0) {
            ds.add(new LoaiPhong(in.nextLine()));
        }
        Collections.sort(ds);
        for (LoaiPhong tmp : ds) {
            System.out.println(tmp);
        }
    }
}
