package pacientesnutricao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class ConsultaDAO {

    public void inserir(Consulta c) throws SQLException {
        String sql = "INSERT INTO consulta (id_paciente, id_usuario, data, horario, tipo, observacoes) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (c.getPaciente() != null && c.getPaciente().getId() > 0) {
                stmt.setInt(1, c.getPaciente().getId());
            } else {
                stmt.setNull(1, Types.INTEGER);
            }

            if (DadosMemoria.usuarioLogado != null && DadosMemoria.usuarioLogado.getId() > 0) {
                stmt.setInt(2, DadosMemoria.usuarioLogado.getId());
            } else {
                stmt.setNull(2, Types.INTEGER);
            }

            if (c.getDataConsulta() != null) {
                stmt.setDate(3, Date.valueOf(c.getDataConsulta()));
            } else {
                stmt.setNull(3, Types.DATE);
            }

            if (c.getHorario() != null) {
                stmt.setTime(4, Time.valueOf(c.getHorario()));
            } else {
                stmt.setNull(4, Types.TIME);
            }

            stmt.setString(5, c.getTipo());
            stmt.setString(6, c.getObservacoes());
            stmt.executeUpdate();
        }
    }

    public List<Consulta> listar() throws SQLException {
        List<Consulta> lista = new ArrayList<>();
        String sql = "SELECT idConsulta, id_paciente, data, horario, tipo, observacoes FROM consulta ORDER BY idConsulta";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int idPaciente = rs.getInt("id_paciente");
                Paciente pacienteEncontrado = buscarPacientePorId(idPaciente);

                Date dataSql = rs.getDate("data");
                LocalDate dataConsulta = (dataSql != null) ? dataSql.toLocalDate() : null;

                Time horaSql = rs.getTime("horario");
                LocalTime horario = (horaSql != null) ? horaSql.toLocalTime() : null;

                Consulta c = new Consulta(
                        rs.getInt("idConsulta"),
                        pacienteEncontrado,
                        dataConsulta,
                        horario,
                        rs.getString("tipo"),
                        rs.getString("observacoes")
                );
                lista.add(c);
            }
        }
        return lista;
    }

    public void excluir(int idConsulta) throws SQLException {
        String sql = "DELETE FROM consulta WHERE idConsulta = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idConsulta);
            stmt.executeUpdate();
        }
    }

    private Paciente buscarPacientePorId(int idPaciente) {
        if (idPaciente <= 0) {
            return null;
        }
        for (Paciente p : DadosMemoria.pacientes) {
            if (p.getId() == idPaciente) {
                return p;
            }
        }
        Paciente pFallback = new Paciente();
        pFallback.setId(idPaciente);
        pFallback.setNome("Paciente #" + idPaciente);
        return pFallback;
    }
}