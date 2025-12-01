package appli;

import appli.dao.EtudiantDAO;
import appli.model.Etudiant;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class Main {
    public static void main(String[] args) {
        try {

            Properties props = new Properties();
            InputStream in = Main.class.getResourceAsStream("/config.properties");
            if (in == null) {
                System.err.println("Fichier config.properties non trouvé !");
                return;
            }
            props.load(in);

            String url = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String password = props.getProperty("db.password");

            try (Connection conn = DriverManager.getConnection(url, user, password)) {
                System.out.println("Connexion réussie !");
                EtudiantDAO dao = new EtudiantDAO(conn);
                dao.ajouter(new Etudiant("Alice", 20));
                for (Etudiant e : dao.liste()) {
                    System.out.println(e);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
