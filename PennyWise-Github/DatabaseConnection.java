import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
public static final String URL = 
"jdbc:mysql://localhost:3306/PennyWise";

private static final String USER = "root";
private static final String PASSWORD = "YOUR_MYSQL_PASSWORD";

public static Connection getConnection(){
try {
    return DriverManager.getConnection(
    URL, USER, PASSWORD
    );
} catch (SQLException e ){
    System.out.println("Connection failed:  " + e.getMessage());
    return null;
}
}
 public static void main(String[] args) {

        Connection conn = getConnection();

        if (conn != null) {
            System.out.println(
                "PennyWise connected successfully!"
            );

            try {
                conn.close();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
