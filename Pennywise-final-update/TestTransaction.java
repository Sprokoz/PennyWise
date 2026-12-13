import java.sql.Date;

public class TestTransaction{
public static void main(String[] args){
Transaction trans = new Transaction(1, "Expense", 150.00, "Lunch", Date.valueOf("2026-12-08"));
TransactionDAO dao = new TransactionDAO();

if(dao.addTransaction(trans)) {
System.out.println("Transaction Saved!");
} else {
System.out.println("OHONO FAILED");
}

}
}