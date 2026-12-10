package pacientesnutricao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DietaDAO {

    public void inserir(Dieta dieta) throws SQLException {
        String sql = "INSERT INTO dieta (id_paciente, plano_alimentar, data_inicio, progresso) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, dieta.getPaciente().getId());
            stmt.setString(2, dieta.getPlanoAlimentar());
            stmt.setDate(3, Date.valueOf(dieta.getDataInicio() != null ? dieta.getDataInicio() : LocalDate.now()));
            stmt.setString(4, dieta.getProgresso());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    dieta.setId(rs.getInt(1));
                }
            }
        }
    }

    public List<Dieta> listar() throws SQLException {
        List<Dieta> lista = new ArrayList<>();
        String sql = "SELECT d.idDieta, d.plano_alimentar, d.data_inicio, d.progresso, " +
                     "p.idPaciente, p.nome, p.cpf, p.telefone, p.email, p.data_nascimento, p.peso_inicial, p.altura " +
                     "FROM dieta d " +
                     "INNER JOIN paciente p ON d.id_paciente = p.idPaciente " +
                     "ORDER BY d.idDieta DESC";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Paciente paciente = new Paciente();
                paciente.setId(rs.getInt("idPaciente"));
                paciente.setNome(rs.getString("nome"));
                paciente.setCpf(rs.getString("cpf"));
                paciente.setTelefone(rs.getString("telefone"));
                paciente.setEmail(rs.getString("email"));
                Date nasc = rs.getDate("data_nascimento");
                if (nasc != null) {
                    paciente.setDataNascimento(nasc.toLocalDate());
                }
                paciente.setPesoInicial(rs.getDouble("peso_inicial"));
                paciente.setAltura(rs.getDouble("altura"));

                Dieta dieta = new Dieta();
                dieta.setId(rs.getInt("idDieta"));
                dieta.setPaciente(paciente);
                dieta.setPlanoAlimentar(rs.getString("plano_alimentar"));
                Date inicio = rs.getDate("data_inicio");
                if (inicio != null) {
                    dieta.setDataInicio(inicio.toLocalDate());
                }
                dieta.setProgresso(rs.getString("progresso"));

                lista.add(dieta);
            }
        }
        return lista;
    }

    public void excluir(int idDieta) throws SQLException {
        String sql = "DELETE FROM dieta WHERE idDieta = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idDieta);
            stmt.executeUpdate();
        }
    }
}