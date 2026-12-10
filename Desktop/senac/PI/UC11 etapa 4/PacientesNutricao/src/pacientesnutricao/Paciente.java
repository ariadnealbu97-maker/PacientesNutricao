package pacientesnutricao;

import java.time.LocalDate;

public class Paciente {
    private int id;

private String nome;

private String cpf;

private String telefone;

private String email;

private LocalDate dataNascimento;

private double pesoInicial;

private double altura;


public Paciente() {
}

public Paciente(int id, String nome, String cpf, String telefone, String email,
                LocalDate dataNascimento, double pesoInicial, double altura) {
    this.id = id;
    this.nome = nome;
    this.cpf = cpf;
    this.telefone = telefone;
    this.email = email;
    this.dataNascimento = dataNascimento;
    this.pesoInicial = pesoInicial;
    this.altura = altura;
    }

public double calcularIMC() {
    if (altura > 0) {
        return pesoInicial / (altura * altura);
    }
    return 0.0;
}
public int getId() {
    return id;
}

public void setId(int id) {
    this.id = id;
}

public String getNome() {
    return nome;
}

public void setNome(String nome) {
    this.nome = nome;
}

public String getCpf() {
    return cpf;
}

public void setCpf(String cpf) {
    this.cpf = cpf;
}

public String getTelefone() {
    return telefone;
}

public void setTelefone(String telefone) {
    this.telefone = telefone;
}

public String getEmail() {
    return email;
}

public void setEmail(String email) {
    this.email = email;
}

public LocalDate getDataNascimento() {
    return dataNascimento;
}

public void setDataNascimento(LocalDate dataNascimento) {
    this.dataNascimento = dataNascimento;
}

public double getPesoInicial() {
    return pesoInicial;
}

public void setPesoInicial(double pesoInicial) {
    this.pesoInicial = pesoInicial;
}

public double getAltura() {
    return altura;
}

public void setAltura(double altura) {
    this.altura = altura;
}
}