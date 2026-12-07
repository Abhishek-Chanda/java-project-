public class Transaction {

    int id;
    String type;
    double amount;
    String category;
    String date;
    String note;

    public Transaction(int id, String type, double amount, String category, String date, String note) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.note = note;
    }
}