package org.example.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoSQL {
    public static Connection conectar() {
        String url = "jdbc:postgresql://localhost:5432/Cursos";
        String user = "postgres";
        String password = "fbed8ef8edb2870f2faf6eacab927e633aba8ff501d52afe03846b058ea3c00e";

        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
