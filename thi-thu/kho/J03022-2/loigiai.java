import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Noi tat ca cac dong thanh 1 xau, cho xuong dong thay bang khoang trong
        StringBuilder sb = new StringBuilder();
        while (sc.hasNextLine()) {
            sb.append(sc.nextLine()).append(" ");
        }

        // Tach cau theo dau . ? !
        String[] cacCau = sb.toString().toLowerCase().split("[.?!]");
        int stt = 0, soTuMax = 0, viTriMax = 0;
        for (String cau : cacCau) {
            cau = cau.trim().replaceAll("\\s+", " ");
            if (cau.isEmpty()) continue; // giua 2 dau ngat cau lien nhau

            stt++;
            int soTu = cau.split(" ").length;
            System.out.println(cau.substring(0, 1).toUpperCase() + cau.substring(1) + " (" + soTu + " tu)");
            if (soTu > soTuMax) { // dung > de giu cau xuat hien dau tien
                soTuMax = soTu;
                viTriMax = stt;
            }
        }
        System.out.println("Cau dai nhat: " + viTriMax);
    }
}
