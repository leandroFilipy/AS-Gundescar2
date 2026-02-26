package br.com.senai.centroweg.GundesCar.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Db {

    private static final String URL = "mysql://root:GfWpAKfehFPZIsJZWYahOqXyiAfXXtqy@mysql.railway.internal:3306/railway";
    private static final String NAME = "root";
    private static final String PASS = "GfWpAKfehFPZIsJZWYahOqXyiAfXXtqy";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, NAME, PASS);
    }

}
