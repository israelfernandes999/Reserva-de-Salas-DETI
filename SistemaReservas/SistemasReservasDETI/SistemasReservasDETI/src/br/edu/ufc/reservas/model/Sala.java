package br.edu.ufc.reservas.model;

public abstract class Sala {
    protected String id;
    protected String nome;
    protected int capacidade;

    public Sala(String id, String nome, int capacidade) {
        this.id = id;
        this.nome = nome;
        this.capacidade = capacidade;
    }

    // Método abstrato: Força as subclasses a definirem suas regras (Polimorfismo)
    public abstract boolean permiteFinalidade(String finalidade);
    public abstract String[] getFinalidadesPermitidas();

    public String getId() { return id; }
    public String getNome() { return nome; }
    public int getCapacidade() { return capacidade; }
    
    // Método auxiliar para salvar no arquivo
    public abstract String getTipo(); 
    
    @Override
    public String toString() {
        return String.format("[%s] %s (Cap: %d) - Tipo: %s", id, nome, capacidade, getTipo());
    }
}