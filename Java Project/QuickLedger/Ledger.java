import java.util.*;

public class Ledger {

    ArrayList<Transaction> list;
    String file;
    int autoID = 1;

    public Ledger(String file) {
        this.file = file;
        list = FileHandler.load(file);

        for (Transaction t : list) {
            if (t.id >= autoID) autoID = t.id + 1;
        }
    }

    // ================= ADD =================
    public void add(String type, Scanner sc) {

        double amount;

        while (true) {
            System.out.print("Amount: ");
            amount = Double.parseDouble(sc.nextLine());

            if (amount > 0) break;
            System.out.println("Negative not allowed!");
        }

        System.out.print("Category: ");
        String category = sc.nextLine();

        System.out.print("Date: ");
        String date = sc.nextLine();

        System.out.print("Note: ");
        String note = sc.nextLine();

        list.add(new Transaction(autoID++, type, amount, category, date, note));

        FileHandler.save(file, list);
    }

    // ================= VIEW =================
    public void view() {
        for (Transaction t : list) {
            System.out.println(t.id + " | " + t.type + " | " + t.amount + " | " + t.category + " | " + t.date + " | " + t.note);
        }
    }

    // ================= EDIT =================
    public void edit(int id, Scanner sc) {

        for (Transaction t : list) {
            if (t.id == id) {

                System.out.print("Amount: ");
                t.amount = Double.parseDouble(sc.nextLine());

                System.out.print("Category: ");
                t.category = sc.nextLine();

                System.out.print("Date: ");
                t.date = sc.nextLine();

                System.out.print("Note: ");
                t.note = sc.nextLine();

                FileHandler.save(file, list);
                return;
            }
        }
    }

    // ================= DELETE =================
    public void delete(int id) {
        list.removeIf(t -> t.id == id);
        FileHandler.save(file, list);
    }

    // ================= REPORT =================
    public void report() {

        double income = 0, expense = 0;
        HashMap<String, Double> cat = new HashMap<>();

        for (Transaction t : list) {

            if (t.type.equals("Income")) income += t.amount;
            else expense += t.amount;

            cat.put(t.category, cat.getOrDefault(t.category, 0.0) + t.amount);
        }

        System.out.println("Income: " + income);
        System.out.println("Expense: " + expense);
        System.out.println("Balance: " + (income - expense));

        System.out.println("Category Report: " + cat);
    }

    // ================= SEARCH =================
    public void search(String key) {

        for (Transaction t : list) {
            if (t.note.toLowerCase().contains(key.toLowerCase()) ||
                t.category.toLowerCase().contains(key.toLowerCase())) {
                System.out.println(t.id + " | " + t.note);
            }
        }
    }

    // ================= FILTER =================
    public void filter(String type) {

        for (Transaction t : list) {
            if (t.type.equalsIgnoreCase(type)) {
                System.out.println(t.id + " | " + t.amount);
            }
        }
    }

    // ================= SORT =================
    public void sort() {
        list.sort((a, b) -> Double.compare(b.amount, a.amount));
        view();
    }

    // ================= CLEAR =================
    public void clear(String file) {
        list.clear();
        new java.io.File(file).delete();
    }

    // ================= EXPORT =================
    public void export(String user) {

        try {
            FileWriter fw = new FileWriter("export_" + user + ".txt");

            for (Transaction t : list) {
                fw.write(t.id + "," + t.type + "," + t.amount + "," + t.category + "," + t.date + "," + t.note + "\n");
            }

            fw.close();

        } catch (Exception e) {}
    }
}