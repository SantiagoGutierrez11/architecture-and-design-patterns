package co.infrastructure.repository;

import co.domain.repositories.IMedicoRepository;
import co.domain.entities.Medico;
import co.domain.entities.TipoMedico;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MedicoRepository implements IMedicoRepository {

    private Connection conn;

    public MedicoRepository() {
        initDatabase();
    }

    @Override
    public boolean save(Medico medico) {
        if (medico == null) {
            return false;
        }

        String sql = "INSERT INTO MEDICO (id, nombre, apellido, tipo, atiendeSiempre) VALUES (?, ?, ?, ?, ?)";

        try {
            this.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setInt(1, medico.getId());
            pstmt.setString(2, medico.getNombre());
            pstmt.setString(3, medico.getApellido());
            pstmt.setString(4, medico.getTipo().name());
            pstmt.setBoolean(5, medico.getAtiendeSiempre());

            pstmt.executeUpdate();
            this.disconnect();
            return true;

        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public List<Medico> findAll() {
        List<Medico> lista = new ArrayList<>();

        String sql = "SELECT * FROM MEDICO";

        try {
            this.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Medico medico = new Medico();
                medico.setId(rs.getInt("id"));
                medico.setNombre(rs.getString("nombre"));
                medico.setApellido(rs.getString("apellido"));
                medico.setTipo(TipoMedico.valueOf(rs.getString("tipo")));
                medico.setAtiendeSiempre(rs.getBoolean("atiendeSiempre"));
                lista.add(medico);
            }

            this.disconnect();
        } catch (SQLException e) {
        }

        return lista;
    }

    @Override
    public void update(Medico entity) {
        String sql = "UPDATE MEDICO SET nombre = ?, apellido = ?, tipo = ?, atiendeSiempre = ? WHERE id = ?";

        try {
            this.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, entity.getNombre());
            pstmt.setString(2, entity.getApellido());
            pstmt.setString(3, entity.getTipo().name());
            pstmt.setBoolean(4, entity.getAtiendeSiempre());
            pstmt.setInt(5, entity.getId());

            pstmt.executeUpdate();
            this.disconnect();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM MEDICO WHERE id = ?";

        try {
            this.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            this.disconnect();
        } catch (SQLException e) {
        }
    }

    private void initDatabase() {
        String sql = "CREATE TABLE IF NOT EXISTS MEDICO ("
                + "id INT PRIMARY KEY, "
                + "nombre VARCHAR(100), "
                + "apellido VARCHAR(100), "
                + "tipo VARCHAR(50), "
                + "atiendeSiempre BOOLEAN"
                + ");";

        try {
            this.connect();
            Statement stmt = conn.createStatement();
            stmt.execute(sql);
            this.disconnect();
        } catch (SQLException ex) {
            Logger.getLogger(MedicoRepository.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void connect() {
        try {
            conn = co.infrastructure.persistence.H2Connection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(MedicoRepository.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void disconnect() {
        try {
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

}
