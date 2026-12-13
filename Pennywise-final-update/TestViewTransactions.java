import java.util.ArrayList;

public class TestViewTransactions {

    public static void main(String[] args) {

        TransactionDAO tdao = new TransactionDAO();

        ArrayList<Transaction> list = tdao.getAllTransactions();

        for (Transaction trans : list) {

            System.out.println("Transaction ID: " + trans.getTransID());
            System.out.println("Category ID: " + trans.getCategoryID());
            System.out.println("Type: " + trans.getTransType());
            System.out.println("Amount: " + trans.getAmount());
            System.out.println("Description: " + trans.getDescription());
            System.out.println("Date: " + trans.getTransDate());

            System.out.println("----------------------");
        }
    }
}
