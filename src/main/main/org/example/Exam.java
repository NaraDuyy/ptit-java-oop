package org.example;
import java.util.*;
import java.io.*;

class HocPhan{
    private String id, ten, nhom, gv;

    public HocPhan(String id, String ten, String nhom, String gv) {
        this.id = id;
        this.ten = ten;
        this.nhom = nhom;
        this.gv = gv;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getNhom() {
        return nhom;
    }

    public void setNhom(String nhom) {
        this.nhom = nhom;
    }

    public String getGv() {
        return gv;
    }

    public void setGv(String gv) {
        this.gv = gv;
    }

    public String toString(){
        return this.id + " " + this.ten + " " + this.nhom;
    }
}
public class Exam {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        HocPhan []a = new HocPhan[n];
        for(int i = 0 ; i < n;i++){
            a[i] = new HocPhan(sc.nextLine(), sc.nextLine(),sc.nextLine(),sc.nextLine());

        }

        Arrays.sort(a, new Comparator<HocPhan>() {
            public int compare(HocPhan a, HocPhan b) {
                if (!a.getId().equals(b.getId())) return a.getId().compareTo(b.getId());
                return a.getNhom().compareTo(b.getNhom());
            }
        });


        int q = sc.nextInt();
        sc.nextLine();
        while(q-->0){
            String s = sc.nextLine();
            System.out.println("Danh sach cho giang vien " + s+":");
            for(HocPhan x : a ){
                if(x.getGv().equals(s)) System.out.println(x);
            }
        }
    }
}
