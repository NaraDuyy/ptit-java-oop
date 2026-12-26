import java.util.*;

class User {
    private String username, password;
    private int dem = 0;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public void dangNhap(String u, String p) {
        if (username.equals(u) && password.equals(p)) dem++;
    }

    public int getDem() { return dem; }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<User> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) ds.add(new User(sc.next(), sc.next()));

        int m = sc.nextInt();
        for (int i = 0; i < m; i++) {
            String u = sc.next(), p = sc.next();
            for (User x : ds) x.dangNhap(u, p);
        }
        for (User x : ds) System.out.print(x.getDem() + " ");
        System.out.println();
    }
}
