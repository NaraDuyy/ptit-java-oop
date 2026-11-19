package J07056;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        int tests = Integer.parseInt(sc.nextLine().trim());
        for (int i = 1; i <= tests; i++) {
            String name = sc.nextLine().trim();
            char type = sc.next().charAt(0);
            int start = sc.nextInt();
            int end = sc.nextInt();
            sc.nextLine();
            Customer c = new Customer(i, name, type, start, end);
            System.out.println(c);
        }
        sc.close();
    }

}
class Customer{
    String name;
    char type;
    int start, end;
    String mkh;
    public Customer(int i, String name, char type, int start, int end) {
        this.name = name;
        this.type = type;
        this.start = start;
        this.end = end;
        this.mkh = String.format("KH%d02", i);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public char getType() {
        return type;
    }

    public void setType(char type) {
        this.type = type;
    }

    public int getStart() {
        return start;
    }

    public void setStart(int start) {
        this.start = start;
    }

    public int getEnd() {
        return end;
    }

    public void setEnd(int end) {
        this.end = end;
    }
    private  static String chuanHoaName(String s){

        return s;
    }
    private  static int exceedQuota(char type, int start, int end){
        int overQuota = 0;
        int quota = end - start;
        if(type == 'A'){
            overQuota = quota - 100;
        } else if (type == 'B'){
            overQuota = quota - 500;
        } else if (type == 'C'){
            overQuota = quota - 200;
        }
        return overQuota;
    }
    private static int vatCalculation(int overQuota){
        return overQuota
    }

}