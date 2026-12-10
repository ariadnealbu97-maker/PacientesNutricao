package pacientesnutricao;

import pacientesnutricao.Paciente;
import java.time.LocalDate;

public class Relatorio {
    private int id;
    private Paciente paciente;
    private LocalDate dataGeracao;
    private String resumo;

    public Relatorio() {
    }

    public Relatorio(int id, Paciente paciente, LocalDate dataGeracao, String resumo) {
        this.id = id;
        this.paciente = paciente;
        this.dataGeracao = dataGeracao;
        this.resumo = resumo;
    }
    public String gerarResumo() {
        String nomePaciente = (paciente != null && paciente.getNome() != null)
                ? paciente.getNome()
                : "Paciente não informado";
        String textoResumo = (resumo != null) ? resumo : "";
        return "Data: " + dataGeracao + " | Paciente: " + nomePaciente + " | Resumo: " + textoResumo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public LocalDate getDataGeracao() {
        return dataGeracao;
    }

    public void setDataGeracao(LocalDate dataGeracao) {
        this.dataGeracao = dataGeracao;
    }

    public String getResumo() {
        return resumo;
    }

    public void setResumo(String resumo) {
        this.resumo = resumo;
    }
}