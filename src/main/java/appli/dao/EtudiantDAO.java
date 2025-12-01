package appli.dao;

import appli.model.Etudiant;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EtudiantDAO {

    private Connection conn;

    public EtudiantDAO(Connection conn) {
        this.conn = conn;
    }

    public void ajouter(Etudiant e) throws SQLException {
        String sql = "INSERT INTO etudiants(nom, age) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, e.getNom());
            stmt.setInt(2, e.getAge());
            stmt.executeUpdate();
        }
    }

    public List<Etudiant> liste() throws SQLException {
        List<Etudiant> list = new ArrayList<>();
        String sql = "SELECT * FROM etudiants";

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Etudiant e = new Etudiant();
                e.setId(rs.getInt("id"));
                e.setNom(rs.getString("nom"));
                e.setAge(rs.getInt("age"));
                list.add(e);
            }
        }
        return list;
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM etudiants WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("Aucun étudiant trouvé avec l'id " + id);
            } else {
                System.out.println("Étudiant avec l'id " + id + " supprimé.");
            }
        }
    }
}
