/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.sql.Connection;
import java.sql.DriverManager;



/**
 *
 * @author Usuario
 */
public class Database {
    private static final String URL = "jdbc:mysql://localhost:3306/empleados?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "1234"; // ← cambia por tu contraseña

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}

