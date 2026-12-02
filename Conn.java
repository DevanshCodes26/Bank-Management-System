
package bank.management.system;

import java.sql.*;

public class Conn {

    Connection connection;
    Statement statement;

    Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/BankSystem",
                    "root",
                    "WJ26@krrps"
            );

            statement = connection.createStatement();

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
