package no.ntnu.idatx1005.demo.dao;

import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseSetup {

    public static void main(String[] args) {
        try (Connection connection = DBConnectionProvider.instance().getConnection()) {
            if (connection != null && !connection.isClosed()) {
                System.out.println("Database connection is working.");
            } else {
                System.out.println("Failed to establish a database connection.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}