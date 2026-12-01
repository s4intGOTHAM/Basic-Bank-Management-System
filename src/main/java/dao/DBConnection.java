package dao;

import java.sql.*;

public class DBConnection {
    //  Declare the connection object and other db variables
    private final Connection conn;

    private static String URL = "jdbc:postgresql://localhost:5432/banking_system";
    private static String username = "postgres";
    private static String password = "jaxn1488.";

//    Constructor to initialize it, it inherits from Exception and has to
//    throw SQLException

    public   DBConnection() throws SQLException {
        this.conn = DriverManager.getConnection(URL, username, password);

    }

    //    Connection method that acts as the getter for the connection object
    public  Connection getConnection() {
        return this.conn;
    }
}
