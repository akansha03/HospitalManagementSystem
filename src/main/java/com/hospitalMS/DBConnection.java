package com.hospitalMS;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBConnection {

    Connection connection;
    Statement statement;

    public DBConnection() {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital_management", "root", "hello@03");
            statement = connection.createStatement();


        } catch(Exception e) {
            e.printStackTrace();
        }

    }


}
