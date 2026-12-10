package pacientesnutricao;

import java.time.LocalDate;
import java.time.LocalTime;

public class Consulta {
    private int id;
    private Paciente paciente;
    private LocalDate dataConsulta;
    private LocalTime horario;
    private String tipo;
    private String observacoes;

    public Consulta() {
    }

    public Consulta(int id, Paciente paciente, LocalDate dataConsulta,
                    LocalTime horario, String tipo, String observacoes) {
        this.id = id;
        this.paciente = paciente;
        this.dataConsulta = dataConsulta;
        this.horario = horario;
        this.tipo = tipo;
        this.observacoes = observacoes;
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

    public LocalDate getDataConsulta() {
        return dataConsulta;
    }

    public void setDataConsulta(LocalDate dataConsulta) {
        this.dataConsulta = dataConsulta;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public void setHorario(LocalTime horario) {
        this.horario = horario;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}