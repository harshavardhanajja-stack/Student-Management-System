import java.sql.Connection;

public class DatabaseConnectionTest {

    public static void main(String[] args) {

        Connection connection = DatabaseConnection.getConnection();

        if (connection != null) {
            System.out.println("JDBC TEST SUCCESSFUL!");

            try {
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("JDBC TEST FAILED!");
        }
    }
}
