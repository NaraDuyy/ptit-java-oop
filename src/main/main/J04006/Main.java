package J04006;

import java.util.Scanner;
class SinhVien{
    private String name;
    private String msv;
    private  String birthDate;
    private  String gradeClass;
    double gpa;

    public SinhVien(String name, String gradeClass, String birthDate, double gpa) {
        this.name = name;
        this.birthDate = birthDate;
        this.gradeClass = gradeClass;
        this.gpa = gpa;
    }

    public static String formatBirthdate(String birthDate){
        String[] temp = birthDate.split("/");
        return String.format("%02d",Integer.parseInt(temp[0])) + "/" + String.format("%02d",Integer.parseInt(temp[1])) + "/" + temp[2];
    }
    public  static String formatGpa(double gpa){
        return String.format("%.2f", gpa);
    }

}
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine().trim();
        String gradeClass = sc.nextLine().trim();
        String birthDate = sc.nextLine().trim();
        double gpa = sc.nextFloat();
        SinhVien sv = new SinhVien(name,gradeClass,birthDate,gpa);
        System.out.println("B20DCCN001 " + name + " " + gradeClass + " " + sv.formatBirthdate(birthDate) + " "  + sv.formatGpa(gpa));
    }
}