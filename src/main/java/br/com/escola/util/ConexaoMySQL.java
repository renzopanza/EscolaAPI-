package br.com.escola.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoMySQL {
    private static final String URL =
            "jdbc:mysql://localhost:3306/escola"
          + "?useSSL=false"
          + "&useUnicode=true"
          + "&characterEncoding=UTF-8"
          + "&serverTimezone=America/Sao_Paulo"
          + "&allowPublicKeyRetrieval=true";

    private static final String USUARIO = "root";
    private static final String SENHA   = "root";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(
                "Driver MySQL não encontrado. Verifique o pom.xml.", e);
        }
    }

    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

    private ConexaoMySQL() { }
}
