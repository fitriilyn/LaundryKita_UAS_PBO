/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.laundrykita;
import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author hp
 */
public class DBConnection {
    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // GANTI "PASSWORD_MYSQL_KAMU" sesuai dengan password MySQL Workbench milikmu
            String url = "jdbc:mysql://localhost:3306/laundrykita";
            String user = "root";
            String password = "03agustus06_"; 

            conn = DriverManager.getConnection(url, user, password);
            
        } catch (Exception e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
        return conn;
    }
}