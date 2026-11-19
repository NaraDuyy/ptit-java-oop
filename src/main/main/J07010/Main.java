package J07010;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("SV.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 1; i <= n; i++) {
            String hoTen = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String ngaySinh = sc.nextLine().trim();
            double gpa = Double.parseDouble(sc.nextLine().trim());
            System.out.println(new SinhVien(i, hoTen, lop, ngaySinh, gpa));
        }
        sc.close();
    }
}
class SinhVien{
    String name,grade,birthDate, msv;
    double gpa;

    public SinhVien(int i, String name, String grade, String birthDate, double gpa) {
        this.name = name;
        this.grade = grade;
        this.birthDate = birthDate;
        this.gpa = gpa;
        this.msv = String.format("B20DCCN%03d", i);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    private static String chuanHoa(String s) {
        String[] a = s.trim().split("/");
        return String.format("%02d/%02d/%s",
                Integer.parseInt(a[0]), Integer.parseInt(a[1]), a[2]);
    }
    @Override
    public String toString() {
        return msv + " " + name + " " + grade + " " + chuanHoa(birthDate) + " "
                + String.format("%.2f", gpa);
    }
}