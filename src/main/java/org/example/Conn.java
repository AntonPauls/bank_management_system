package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Conn {
    private Conn() {
    }

    public static Connection open() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/bankmanagementsystem", "root", "");
    }
}
