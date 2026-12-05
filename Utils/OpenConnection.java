package Utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class OpenConnection {

    String url  = "jdbc:mysql://root@127.0.0.1:3306/sante";
    String user = "root";
    String mdp  = "root";

    public OpenConnection() {};

    public static Connection openConnection(url,user,mdp) {
        return DriverManager.getConnection(url,user,mdp);
    }

}