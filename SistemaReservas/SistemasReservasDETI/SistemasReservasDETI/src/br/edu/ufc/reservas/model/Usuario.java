package br.edu.ufc.reservas.model;

public class Usuario {
    private String matricula;
    private String nome;
    private String setor;

    public Usuario(String matricula, String nome, String setor) {
        this.matricula = matricula;
        this.nome = nome;
        this.setor = setor;
    }

    public String getMatricula() { return matricula; }
    public String getNome() { return nome; }
    public String getSetor() { return setor; }

    public String toCSV() {
        return matricula + ";" + nome + ";" + setor;
    }
}