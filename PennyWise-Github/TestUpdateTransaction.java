import java.sql.Date;

public class TestUpdateTransaction {

    public static void main(String[] args) {

        TransactionDAO tdao = new TransactionDAO();

        Transaction trans = new Transaction(
            6,              // Transaction ID
            1,              // Category ID
            "Kent's Capital",
            10000000,         // New amount
            "Updated Lunch",
            Date.valueOf("2026-12-09")
        );

        if (tdao.updateTransaction(trans)) {
            System.out.println("Transaction updated!");
        } else {
            System.out.println("Transaction not found.");
        }
    }
}
