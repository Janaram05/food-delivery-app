package com.tap.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =System.getenv("DB_URL");


    private static final String UNAME = System.getenv("DB_USER");
    private static final String PASS = System.getenv("DB_PASSWORD");

    private static Connection con = null;

    public static Connection getConnection() {

        try {

        	
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(URL, UNAME, PASS);

        } catch (ClassNotFoundException | SQLException e) {

            e.printStackTrace();
        }

        return con;
    }
}