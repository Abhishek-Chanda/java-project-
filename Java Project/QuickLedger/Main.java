import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserAuth auth = new UserAuth();
        String user = auth.loginOrRegister();

        if (user == null) return;

        Ledger ledger = new Ledger("data_" + user + ".txt");

        while (true) {

            System.out.println("\n==== QUICKLEDGER MENU ====");
            System.out.println("1.Add Income");
            System.out.println("2.Add Expense");
            System.out.println("3.View");
            System.out.println("4.Edit");
            System.out.println("5.Delete");
            System.out.println("6.Report");
            System.out.println("7.Search");
            System.out.println("8.Filter");
            System.out.println("9.Sort");
            System.out.println("10.Export");
            System.out.println("11.Clear");
            System.out.println("12.Exit");

            int ch = Integer.parseInt(sc.nextLine());

            if (ch == 1) ledger.add("Income", sc);
            else if (ch == 2) ledger.add("Expense", sc);
            else if (ch == 3) ledger.view();
            else if (ch == 4) {
                System.out.print("ID: ");
                ledger.edit(Integer.parseInt(sc.nextLine()), sc);
            }
            else if (ch == 5) {
                System.out.print("ID: ");
                ledger.delete(Integer.parseInt(sc.nextLine()));
            }
            else if (ch == 6) ledger.report();
            else if (ch == 7) {
                System.out.print("Key: ");
                ledger.search(sc.nextLine());
            }
            else if (ch == 8) {
                System.out.print("Type: ");
                ledger.filter(sc.nextLine());
            }
            else if (ch == 9) ledger.sort();
            else if (ch == 10) ledger.export(user);
            else if (ch == 11) ledger.clear("data_" + user + ".txt");
            else break;
        }
    }
}