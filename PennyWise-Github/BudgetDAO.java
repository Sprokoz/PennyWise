import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;

public class BudgetDAO {

    // ADD BUDGET
    public boolean addBudget(Budget budget) {

        String sql = "INSERT INTO budgets "
            + "(category_id, monthly_limit, budget_month, budget_year) "
            + "VALUES (?, ?, ?, ?)";

        try {
            Connection conn = DatabaseConnection.getConnection();

            if (conn == null) {
                return false;
            }

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, budget.getCategoryID());
            ps.setDouble(2, budget.getMonthlyLimit());
            ps.setInt(3, budget.getBudgetMonth());
            ps.setInt(4, budget.getBudgetYear());

            int rows = ps.executeUpdate();

            ps.close();
            conn.close();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public ArrayList<Budget> getAllBudgets() {

        ArrayList<Budget> list = new ArrayList<>();

        String sql = "SELECT * FROM budgets";

        try {
            Connection conn = DatabaseConnection.getConnection();

            if (conn == null) {
                return list;
            }

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Budget budget = new Budget(
                    rs.getInt("budget_id"),
                    rs.getInt("category_id"),
                    rs.getDouble("monthly_limit"),
                    rs.getInt("budget_month"),
                    rs.getInt("budget_year")
                );

                list.add(budget);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return list;
    }
     public boolean deleteBudget(int budgetID) {

        String sql = "DELETE FROM budgets WHERE budget_id = ?";

        try {
            Connection conn = DatabaseConnection.getConnection();

            if (conn == null) {
                return false;
            }

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, budgetID);

            int rows = ps.executeUpdate();

            ps.close();
            conn.close();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public boolean updateBudget(Budget budget) {

        String sql = "UPDATE budgets SET "
            + "category_id = ?, "
            + "monthly_limit = ?, "
            + "budget_month = ?, "
            + "budget_year = ? "
            + "WHERE budget_id = ?";

        try {
            Connection conn = DatabaseConnection.getConnection();

            if (conn == null) {
                return false;
            }

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, budget.getCategoryID());
            ps.setDouble(2, budget.getMonthlyLimit());
            ps.setInt(3, budget.getBudgetMonth());
            ps.setInt(4, budget.getBudgetYear());
            ps.setInt(5, budget.getBudgetID());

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
