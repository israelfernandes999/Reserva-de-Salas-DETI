package br.edu.ufc.reservas.model;

public class Auditorio extends Sala {
    public Auditorio(String id, String nome, int capacidade) {
        super(id, nome, capacidade);
    }

    @Override
    public boolean permiteFinalidade(String finalidade) {
        // Exemplo: Auditório só para eventos grandes
        return finalidade.equalsIgnoreCase("palestra") || 
               finalidade.equalsIgnoreCase("evento") || 
               finalidade.equalsIgnoreCase("formatura");
    }

    @Override
    public String getTipo() { return "AUDITORIO"; }

    @Override
    public String[] getFinalidadesPermitidas() {
        return new String[]{"Palestra", "Evento", "Aula"};
    }

}