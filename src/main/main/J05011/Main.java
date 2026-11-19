package J05011;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class GameThu05011 {
    private String id;
    private String name;
    private int minutes;

    public GameThu05011(String id, String name, int minutes) {
        this.id = id;
        this.name = name;
        this.minutes = minutes;
    }

    public int getMinutes() {
        return minutes;
    }

    @Override
    public String toString() {
        return String.format("%s  %s %d gio %d phut", id, name, minutes / 60, minutes % 60);
    }
}

public class Main {
    private static String nextNonEmpty(Scanner sc) {
        String line = sc.nextLine().trim();
        while (line.isEmpty()) {
            line = sc.nextLine().trim();
        }
        return line;
    }

    private static int toMinutes(String time) {
        String[] parts = time.split(":");
        return Integer.parseInt(parts[0].trim()) * 60 + Integer.parseInt(parts[1].trim());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(nextNonEmpty(sc));
        List<GameThu05011> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String id = nextNonEmpty(sc);
            String name = nextNonEmpty(sc);
            int in = toMinutes(nextNonEmpty(sc));
            int out = toMinutes(nextNonEmpty(sc));
            int duration = out - in;
            if (duration < 0) {
                duration += 24 * 60;
            }
            list.add(new GameThu05011(id, name, duration));
        }
        list.sort((a, b) -> Integer.compare(b.getMinutes(), a.getMinutes()));
        for (GameThu05011 g : list) {
            System.out.println(g);
        }
    }
}
