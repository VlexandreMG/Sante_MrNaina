package Utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class OpenConnection {

    String url  = "jdbc:mysql://root@127.0.0.1:3306/sante";
    String user = "root";
    String mdp  = "root";

    public OpenConnection() {};

    public static Connection openConnection(String url, String user, String mdp) throws Exception{
        try (Connection c = DriverManager.getConnection(url,user,mdp)) {
            return c;
        } catch (Exception e) {
            throw new Exception("N'arrive pas à se connecter à la base." + e);
        }
    }

}