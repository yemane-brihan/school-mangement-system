
package schoolmanagement.model;
import java.sql.Connection;
import java.sql.DriverManager;
// import com.mysql.cj.jdbc.Driver;


// import java.sql.Connection;
// import java.sql.DriverManager;
import java.sql.SQLException;

public class TestJDBC {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/";
        String username = "root";
        String password = "yemane@1997";

        try {
            Connection connection = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Connected to MySQL successfully!");

            connection.close();

        } catch (SQLException e) {
            System.out.println("Connection failed!");
            System.out.println(e.getMessage());
        }
    }
}
