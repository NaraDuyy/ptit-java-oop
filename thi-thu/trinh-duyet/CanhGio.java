/** Hop.java chen loi goi CanhGio.n() vao dau moi vong lap va moi ham cua nguoi nop, de dung duoc vong lap vo han. */
public class CanhGio {
    static final class HetGio extends Error { HetGio() { super("Qua thoi gian", null, false, false); } }

    static long han, nghi;
    static int dem;

    static void dat(long ms) { long t = System.nanoTime(); han = t + ms * 1000000; nghi = t + 100000000; dem = 0; }

    public static void n() {
        if ((++dem & 63) != 0) return;
        long t = System.nanoTime();
        if (t - han > 0) throw new HetGio();
        // Cu 0,1 giay nhuong cho trinh duyet mot chut de trang khong bi dung hinh
        if (t - nghi > 0) {
            try { Thread.sleep(1); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            nghi = System.nanoTime() + 100000000;
        }
    }
}
