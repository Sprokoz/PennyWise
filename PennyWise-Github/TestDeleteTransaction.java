    public class TestDeleteTransaction {

    public static void main(String[] args) {

        TransactionDAO tdao = new TransactionDAO();

        if (tdao.deleteTransaction(7)) {
            System.out.println("Transaction deleted!");
        } else {
            System.out.println("Transaction not found.");
        }
    }
}
