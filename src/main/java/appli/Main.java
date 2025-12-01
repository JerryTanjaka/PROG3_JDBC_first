package appli;

import appli.dao.EtudiantDAO;
import appli.model.Etudiant;

import java.sql.Connection;
import java.sql.DriverManager;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/cours_jdbc";
        String user = "postgres";
        String password = "ton_mot_de_passe";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            System.out.println("Connexion réussie !");

            EtudiantDAO dao = new EtudiantDAO(conn);
            dao.ajouter(new Etudiant("Alice", 20));
            for (Etudiant e : dao.liste()) {
                System.out.println(e);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
