package br.edu.ufc.reservas.model;

public class SalaSeminario extends Sala {
    public SalaSeminario(String id, String nome, int capacidade) {
        super(id, nome, capacidade);
    }

    @Override
    public boolean permiteFinalidade(String finalidade) {
        return finalidade.equalsIgnoreCase("aula") || 
               finalidade.equalsIgnoreCase("apresentacao") || 
               finalidade.equalsIgnoreCase("seminario");
    }

    @Override
    public String getTipo() { return "SEMINARIO"; }

    @Override
    public String[] getFinalidadesPermitidas() {
        return new String[]{"Seminário", "Palestra", "Aula"};
    }

}