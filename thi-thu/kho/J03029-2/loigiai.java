import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    static int cauKe = 0, cauHoi = 0, cauCam = 0;

    // Chuan hoa 1 cau roi in ra, dau la dau ngat cau
    static void inCau(String cau, char dau) {
        // bo khoang trong quanh dau , : ; roi them dung 1 khoang trong phia sau ($1 la dau tim duoc)
        cau = cau.replaceAll("\\s*([,:;])\\s*", "$1 ");
        cau = cau.trim().replaceAll("\\s+", " ").toLowerCase();
        if (cau.isEmpty()) return;

        System.out.println(cau.substring(0, 1).toUpperCase() + cau.substring(1) + dau);
        if (dau == '.') cauKe++;
        else if (dau == '?') cauHoi++;
        else cauCam++;
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("VANBAN.in"));
        while (sc.hasNextLine()) {
            String dong = sc.nextLine();
            String cau = "";
            for (char c : dong.toCharArray()) {
                if (c == '.' || c == '?' || c == '!') {
                    inCau(cau, c);
                    cau = "";
                } else {
                    cau += c;
                }
            }
            inCau(cau, '.'); // het dong ma chua co dau ngat cau
        }
        sc.close();
        System.out.println("Cau ke: " + cauKe + ", cau hoi: " + cauHoi + ", cau cam: " + cauCam);
    }
}
