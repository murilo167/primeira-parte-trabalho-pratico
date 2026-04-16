package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexaoDAO {

    public static Connection conectar() {
        try {
            String url = "jdbc:mysql://localhost:3306/dbpoo";
            String user = "root";
            String password = "";

            return DriverManager.getConnection(url, user, password);

        } catch (Exception e) {
            System.out.println("Erro na conexão: " + e.getMessage());
            return null;
        }
    }

   
}
