package Test;

import java.sql.*;

public class TestConnexion {
    public static void main(String[] args) throws Exception {
        String url  = "jdbc:mysql://127.0.0.1:3306/sante";
        String user = "root";
        String mdp  = "root";

        // Ce que "l'utilisateur" tape dans le champ de recherche :
        String saisie = "' OR '1'='1";

        try (Connection c = DriverManager.getConnection(url, user, mdp)) {

            // ===== VERSION 1 : feuille blanche (Statement) =====
            String sql1 = "SELECT * FROM patient WHERE nom = '" + saisie + "'";
            System.out.println("SQL envoyé : " + sql1);
            try (Statement st = c.createStatement();
                 ResultSet rs = st.executeQuery(sql1)) {
                System.out.println("--- Résultat Statement ---");
                while (rs.next()) {
                    System.out.println(rs.getInt("id") + " | " + rs.getString("nom") + " | " + rs.getInt("age"));
                }
            }

            // ===== VERSION 2 : formulaire (PreparedStatement) =====
            String sql2 = "SELECT * FROM patient WHERE nom = ?";
            try (PreparedStatement ps = c.prepareStatement(sql2)) {
                ps.setString(1, saisie);
                try (ResultSet rs = ps.executeQuery()) {
                    System.out.println("--- Résultat PreparedStatement ---");
                    while (rs.next()) {
                        System.out.println(rs.getInt("id") + " | " + rs.getString("nom") + " | " + rs.getInt("age"));
                    }
                }
            }
        }
    }
}