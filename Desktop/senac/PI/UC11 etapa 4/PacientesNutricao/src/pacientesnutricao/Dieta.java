package pacientesnutricao;

import java.time.LocalDate;

public class Dieta {
    private int id;
    private Paciente paciente;
    private String planoAlimentar;
    private LocalDate dataInicio;
    private String progresso;

    public Dieta() {
    }

    public Dieta(int id, Paciente paciente, String planoAlimentar,
                 LocalDate dataInicio, String progresso) {
        this.id = id;
        this.paciente = paciente;
        this.planoAlimentar = planoAlimentar;
        this.dataInicio = dataInicio;
        this.progresso = progresso;
    }
    public void registrarDieta(Paciente paciente, String planoAlimentar, LocalDate dataInicio) {
        this.paciente = paciente;
        this.planoAlimentar = planoAlimentar;
        this.dataInicio = dataInicio;
    }

    public void atualizarProgresso(String novoProgresso) {
        this.progresso = novoProgresso;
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

    public String getPlanoAlimentar() {
        return planoAlimentar;
    }

    public void setPlanoAlimentar(String planoAlimentar) {
        this.planoAlimentar = planoAlimentar;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public String getProgresso() {
        return progresso;
    }

    public void setProgresso(String progresso) {
        this.progresso = progresso;
    }
}