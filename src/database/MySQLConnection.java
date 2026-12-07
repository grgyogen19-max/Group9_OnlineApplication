
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import database.DataConnection;

public class MySQLConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/group9_onlineapplication";

    private static final String USER = "root";
    private static final String PASSWORD = "Aj981580@7637";

    public static Connection getConnection() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            System.out.println("MySQL Connected Successfully!");
            return con;

        } catch (ClassNotFoundException | SQLException e) {

            System.out.println("MySQL Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }

    public static void main(String[] args) {

        try (Connection con = getConnection()) {

            if (con != null) {
                System.out.println("Connection Successful!");
            } else {
                System.out.println("Connection Failed!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
