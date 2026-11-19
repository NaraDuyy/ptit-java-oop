package J03022;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        while (sc.hasNextLine()) {
            sb.append(sc.nextLine()).append(' ');
        }
        String text = sb.toString().toLowerCase().replaceAll("\\s+", " ");
        String[] sentences = text.split("[.?!]");
        for (String sentence : sentences) {
            String s = sentence.trim();
            if (!s.matches(".*[a-z0-9].*")) {
                continue;
            }
            System.out.println(s.substring(0, 1).toUpperCase() + s.substring(1));
        }
    }
}
