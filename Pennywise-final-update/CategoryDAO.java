import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CategoryDAO {

    // ADD CATEGORY
    public boolean addCategory(Category cat) {

        String sql = "INSERT INTO categories "
            + "(category_name, category_type) "
            + "VALUES (?, ?)";

        try {
            Connection conn = DatabaseConnection.getConnection();

            if (conn == null) {
                return false;
            }

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, cat.getCategoryName());
            ps.setString(2, cat.getCategoryType());

            int rows = ps.executeUpdate();

            ps.close();
            conn.close();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public ArrayList<Category> getAllCategories() {

        ArrayList<Category> list = new ArrayList<>();

        String sql = "SELECT * FROM categories";

        try {
            Connection conn = DatabaseConnection.getConnection();

            if (conn == null) {
                return list;
            }

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Category cat = new Category(
                    rs.getInt("category_id"),
                    rs.getString("category_name"),
                    rs.getString("category_type")
                );

                list.add(cat);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return list;
    }
    public boolean deleteCategory(int categoryID) {

    String sql = "DELETE FROM categories WHERE category_id = ?";

    try {
        Connection conn = DatabaseConnection.getConnection();

        if (conn == null) {
            return false;
        }

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, categoryID);

        int rows = ps.executeUpdate();

        ps.close();
        conn.close();

        return rows > 0;

    } catch (SQLException e) {
        System.out.println(e.getMessage());
        return false;
    }
}
public boolean updateCategory(Category cat) {

    String sql = "UPDATE categories SET "
        + "category_name = ?, "
        + "category_type = ? "
        + "WHERE category_id = ?";

    try {
        Connection conn = DatabaseConnection.getConnection();

        if (conn == null) {
            return false;
        }

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, cat.getCategoryName());
        ps.setString(2, cat.getCategoryType());
        ps.setInt(3, cat.getCategoryID());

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
