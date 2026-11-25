package HELLOJAR;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Subject {
    private String id;
    private String name;
    private int credit;

    public Subject(String id, String name, int credit) {
        this.id = id;
        this.name = name;
        this.credit = credit;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCredit() {
        return credit;
    }
}

class Student {
    private String id;
    private String name;
    private List<Subject> subjects = new ArrayList<>();

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public void addSubject(Subject subject) {
        subjects.add(subject);
    }
}

class Rule {
    private String id;
    private String name;
    private double unitPrice;

    public Rule(String id, String name, double unitPrice) {
        this.id = id;
        this.name = name;
        this.unitPrice = unitPrice;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getUnitPrice() {
        return unitPrice;
    }
}

class Invoice {
    private Student student;
    private Rule rule;

    public Invoice(Student student, Rule rule) {
        this.student = student;
        this.rule = rule;
    }

    public Student getStudent() {
        return student;
    }

    public Rule getRule() {
        return rule;
    }

    public double getTotal() {
        double total = 0;
        for (Subject s : student.getSubjects()) {
            total += s.getCredit() * rule.getUnitPrice();
        }
        return total;
    }
}

class InvoiceView {
    static String formatTien(double t) {
        if (t == Math.floor(t) && Math.abs(t) < 1e15) {
            return String.format("%.1f", t);
        }
        return java.math.BigDecimal.valueOf(t).toPlainString();
    }

    public static void show(Invoice invoice) {
        Student st = invoice.getStudent();
        System.out.println("Mã sinh viên: " + st.getId());
        System.out.println("Họ tên: " + st.getName());
        System.out.println("Các môn học:");
        for (Subject s : st.getSubjects()) {
            System.out.println(s.getName());
        }
        System.out.println("Học phí phải nộp là: " + formatTien(invoice.getTotal()));
        System.out.println("Theo QĐ: " + invoice.getRule().getId());
    }
}

class PaymentController {
    public Invoice getInvoice() {
        Scanner sc = new Scanner(System.in);
        String id = sc.nextLine().trim();
        String name = sc.nextLine().trim();
        Student student = new Student(id, name);
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String subjectId = sc.nextLine().trim();
            String subjectName = sc.nextLine().trim();
            int credit = Integer.parseInt(sc.nextLine().trim());
            student.addSubject(new Subject(subjectId, subjectName, credit));
        }
        String ruleId = sc.nextLine().trim();
        String ruleName = sc.nextLine().trim();
        double price = Double.parseDouble(sc.nextLine().trim());
        sc.close();
        return new Invoice(student, new Rule(ruleId, ruleName, price));
    }
}

public class Main {
    public static void main(String[] args) {
        PaymentController pc = new PaymentController();
        Invoice invoice = pc.getInvoice();
        InvoiceView.show(invoice);
    }
}
