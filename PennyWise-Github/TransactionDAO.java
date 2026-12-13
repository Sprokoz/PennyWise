import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;

public class TransactionDAO {

    // 1. ADD TRANSACTION
    public boolean addTransaction(Transaction trans) {

        String sql = "INSERT INTO transactions "
            + "(category_id, transaction_type, amount, "
            + "description, transaction_date) "
            + "VALUES (?, ?, ?, ?, ?)";

        try {
            Connection conn = DatabaseConnection.getConnection();

            if (conn == null) {
                return false;
            }

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, trans.getCategoryID());
            ps.setString(2, trans.getTransType());
            ps.setDouble(3, trans.getAmount());
            ps.setString(4, trans.getDescription());
            ps.setDate(5, trans.getTransDate());

            ps.executeUpdate();

            ps.close();
            conn.close();

            return true;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // 2. GET ALL TRANSACTIONS
    public ArrayList<Transaction> getAllTransactions() {

        ArrayList<Transaction> list = new ArrayList<>();

        String sql = "SELECT * FROM transactions";

        try {
            Connection conn = DatabaseConnection.getConnection();

            if (conn == null) {
                return list;
            }

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Transaction trans = new Transaction(
    rs.getInt("transaction_id"),
    rs.getInt("category_id"),
    rs.getString("transaction_type"),
    rs.getDouble("amount"),
    rs.getString("description"),
    rs.getDate("transaction_date")
);

                list.add(trans);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return list;
    }

    // 3. DELETE TRANSACTION
    public boolean deleteTransaction(int transID) {

        String sql = "DELETE FROM transactions WHERE transaction_id = ?";

        try {
            Connection conn = DatabaseConnection.getConnection();

            if (conn == null) {
                return false;
            }

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, transID);

            int rows = ps.executeUpdate();

            ps.close();
            conn.close();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
     public boolean updateTransaction(Transaction trans) {

        String sql = "UPDATE transactions SET "
            + "category_id = ?, "
            + "transaction_type = ?, "
            + "amount = ?, "
            + "description = ?, "
            + "transaction_date = ? "
            + "WHERE transaction_id = ?";

        try {
            Connection conn = DatabaseConnection.getConnection();

            if (conn == null) {
                return false;
            }

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, trans.getCategoryID());
            ps.setString(2, trans.getTransType());
            ps.setDouble(3, trans.getAmount());
            ps.setString(4, trans.getDescription());
            ps.setDate(5, trans.getTransDate());
            ps.setInt(6, trans.getTransID());

            int rows = ps.executeUpdate();

            ps.close();
            conn.close();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}
