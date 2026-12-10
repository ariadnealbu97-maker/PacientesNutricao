package pacientesnutricao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    public void inserir(Paciente p) throws SQLException {
        String sql = "INSERT INTO paciente (nome, cpf, telefone, email, data_nascimento, peso_inicial, altura) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getCpf());
            stmt.setString(3, p.getTelefone());
            stmt.setString(4, p.getEmail());
            if (p.getDataNascimento() != null) {
                stmt.setDate(5, Date.valueOf(p.getDataNascimento()));
            } else {
                stmt.setNull(5, java.sql.Types.DATE);
            }
            stmt.setDouble(6, p.getPesoInicial());
            stmt.setDouble(7, p.getAltura());
            stmt.executeUpdate();
        }
    }

    public List<Paciente> listar() throws SQLException {
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT idPaciente, nome, cpf, telefone, email, data_nascimento, peso_inicial, altura FROM paciente ORDER BY idPaciente";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Date dataSql = rs.getDate("data_nascimento");
                LocalDate nascimento = (dataSql != null) ? dataSql.toLocalDate() : null;
                Paciente p = new Paciente(
                        rs.getInt("idPaciente"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("telefone"),
                        rs.getString("email"),
                        nascimento,
                        rs.getDouble("peso_inicial"),
                        rs.getDouble("altura")
                );
                lista.add(p);
            }
        }
        return lista;
    }

    public void excluir(int idPaciente) throws SQLException {
        String sql = "DELETE FROM paciente WHERE idPaciente = ?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPaciente);
            stmt.executeUpdate();
        }
    }
}