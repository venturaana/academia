package com.classes.Conexao;
import java.sql.*;
public class Conexao {
    public static Connection conectar() throws SQLException {
        String url = System.getenv("ACADEMIA_URL");
        if (url == null) url = "jdbc:mysql://localhost:3306/sistema_academia";
        return DriverManager.getConnection(url, System.getenv("ACADEMIA_USUARIO"), System.getenv("ACADEMIA_SENHA"));
    }
}

