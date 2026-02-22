package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Database {

    private Connection conn;
    private Statement stmt;

    public Database() {
    System.out.println("ENTRO AL CONSTRUCTOR Database");

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");

        conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/tienda",
            "root",
            "Admin$1234"
        );

        stmt = conn.createStatement();
        System.out.println("CONEXIÓN A BD OK");

    } catch (Exception e) {
        System.out.println("ERROR DE CONEXIÓN");
        e.printStackTrace();
    }

    }

    public ResultSet ExecuteQuery(String sql) {
        try {
            System.out.println("QUERY: " + sql);
            return stmt.executeQuery(sql);
        } catch (Exception e) {
            System.out.println("ERROR ExecuteQuery");
            e.printStackTrace();
            return null;
        }
    }

    public void ExecuteUpdate(String sql) {
        try {
            System.out.println("?UPDATE: " + sql);
            stmt.executeUpdate(sql);
        } catch (Exception e) {
            System.out.println("ERROR ExecuteUpdate");
            e.printStackTrace();
        }
    }

        public Connection getConnection() {
        return conn;
    }
}
