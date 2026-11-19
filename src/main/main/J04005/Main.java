package J04005;

import java.util.Scanner;
class ThiSinh{
    private String name;
    private String birthdate;
    private double grade1, grade2, grade3;

    public ThiSinh(String name, String birthdate, double grade1, double grade2, double grade3) {
        this.name = name;
        this.birthdate = birthdate;
        this.grade1 = grade1;
        this.grade2 = grade2;
        this.grade3 = grade3;
    }

    public String getSum(double grade1, double grade2, double grade3){
        return String.format("%.1f", grade1 + grade2 +grade3);
    }
}
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine().trim();
        String birthdate = sc.nextLine().trim();
        double grade1 = sc.nextFloat();
        double grade2 = sc.nextFloat();
        double grade3 = sc.nextFloat();


        ThiSinh ts = new ThiSinh(name,birthdate,grade1,grade2,grade3);
        System.out.println(name + " "  + birthdate + " " + ts.getSum(grade1,grade2,grade3));
    }
}