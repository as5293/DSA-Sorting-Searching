import java.util.*;

class Transaction {
    String id;
    double fee;
    String timestamp;

    public Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return id + ":" + fee + "@" + timestamp;
    }
}

public class FeeSorting {   // ✅ THIS makes it runnable

    public static void main(String[] args) {

        ArrayList<Transaction> list = new ArrayList<>();


        list.add(new Transaction("id1", 10.5, "10:00"));
        list.add(new Transaction("id2", 25.0, "09:30"));
        list.add(new Transaction("id3", 5.0, "10:15"));

        System.out.println("Transactions:");
        for (Transaction t : list) {
            System.out.println(t);
        }
    }
}