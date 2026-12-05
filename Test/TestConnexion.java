package Test;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnexion {
    public static void main(String[] args) throws Exception {
        String url  = "jdbc:mysql://root@127.0.0.1:3306/sante";
        String user = "root";
        String mdp  = "root";

        try (Connection c = DriverManager.getConnection(url, user, mdp)) {
            System.out.println("Connecté à : " + c.getMetaData().getDatabaseProductName()
                             + " " + c.getMetaData().getDatabaseProductVersion());
        }
    }
}