package Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.sql.Date;
import Dto.Personne;
import Dto.Role;

import com.lovapinto.RepositoryAnnotation;

@RepositoryAnnotation 
public class PersonneRepository {
    private Connection connection;

    private static final String SELECT = "SELECT p.id, p.nom, p.prenom, p.date_naissance, p.sexe, "
            + "p.telephone, p.email, p.mdp, p.id_role, r.type_role "
            + "FROM personne p LEFT JOIN role r ON p.id_role = r.id";

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    public List<Personne> findAll() {
        List<Personne> personnes = new ArrayList<>();
        if (connection == null) {
            return personnes;
        }
        try (PreparedStatement stmt = connection.prepareStatement(SELECT);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                personnes.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return personnes;
    }

    public List<Personne> findById(int id_personne) {
        List<Personne> personnes = new ArrayList<>();
        if (connection == null) {
            return personnes;
        }
        try (PreparedStatement stmt = connection.prepareStatement(SELECT + " WHERE p.id = ?")) {
            stmt.setInt(1, id_personne);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    personnes.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return personnes;
    }

    public Personne insert(Personne personne) {
        if (connection == null) {
            return null;
        }
        String sql = "INSERT INTO personne (nom, prenom, date_naissance, sexe, mdp, email, telephone, id_role) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            fillPersonneValues(stmt, personne, false);
            stmt.executeUpdate();
            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    personne.setId(keys.getInt(1));
                }
            }
            return personne;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public int update(Personne personne) {
        if (connection == null) {
            return 0;
        }
        String sql = "UPDATE personne SET nom = ?, prenom = ?, date_naissance = ?, sexe = ?, mdp = ?, "
                + "email = ?, telephone = ?, id_role = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            fillPersonneValues(stmt, personne, true);
            return stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int delete(int id_personne) {
        if (connection == null) {
            return 0;
        }
        try (PreparedStatement stmt = connection.prepareStatement("DELETE FROM personne WHERE id = ?")) {
            stmt.setInt(1, id_personne);
            return stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
//ilaina @ resaka insert sy update
    private void fillPersonneValues(PreparedStatement stmt, Personne personne, boolean includeId)
            throws SQLException {
        stmt.setString(1, personne.getNom());
        stmt.setString(2, personne.getPrenom());
        if (personne.getDateNaissance() == null) {
            stmt.setDate(3, null);
        } else {
            stmt.setDate(3, new Date(personne.getDateNaissance().getTime()));
        }
        stmt.setString(4, personne.getSexe());
        stmt.setString(5, personne.getMdp());
        stmt.setString(6, personne.getEmail());
        stmt.setString(7, personne.getTelephone());
        stmt.setInt(8, personne.getRole() == null ? 0 : personne.getRole().getId());
        if (includeId) {
            stmt.setInt(9, personne.getId());
        }
    }
//ilaina @ resaka select
    private Personne mapRow(ResultSet rs) throws SQLException {
        Personne personne = new Personne();
        personne.setId(rs.getInt("id"));
        personne.setNom(rs.getString("nom"));
        personne.setPrenom(rs.getString("prenom"));
        personne.setDateNaissance(rs.getDate("date_naissance"));
        personne.setSexe(rs.getString("sexe"));
        personne.setTelephone(rs.getString("telephone"));
        personne.setEmail(rs.getString("email"));
        personne.setMdp(rs.getString("mdp"));

        Role role = new Role();
        role.setId(rs.getInt("id_role"));
        role.setType(rs.getString("type_role"));
        personne.setRole(role);
        return personne;
    }
}
