import java.io.*;
import java.util.*;

public class UserAuth {

    Scanner sc = new Scanner(System.in);
    private final String FILE = "users.txt";

    public String loginOrRegister() {

        System.out.println("1. Register");
        System.out.println("2. Login");

        int ch = Integer.parseInt(sc.nextLine());

        if (ch == 1) return register();
        else return login();
    }

    private String register() {

        try {
            System.out.print("Username: ");
            String u = sc.nextLine();

            System.out.print("Password: ");
            String p = sc.nextLine();

            FileWriter fw = new FileWriter(FILE, true);
            fw.write(u + "," + p + "\n");
            fw.close();

            System.out.println("Registered!");
            return u;

        } catch (Exception e) {
            return null;
        }
    }

    private String login() {

        try {
            System.out.print("Username: ");
            String u = sc.nextLine();

            System.out.print("Password: ");
            String p = sc.nextLine();

            BufferedReader br = new BufferedReader(new FileReader(FILE));
            String line;

            while ((line = br.readLine()) != null) {

                String[] d = line.split(",");

                if (d[0].equals(u) && d[1].equals(p)) {
                    System.out.println("Login Success!");
                    return u;
                }
            }

        } catch (Exception e) {}

        System.out.println("Login Failed!");
        return null;
    }
}