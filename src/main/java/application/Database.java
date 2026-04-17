package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
	 public static Connection methodConnect() throws SQLException {
     String databasename = "clinic2025";
     String user     = "root";
     String password = "cisco123";
     String url      = "jdbc:mysql://localhost:3306/" + databasename;

   
        return DriverManager.getConnection(url, user, password);
    }
}


