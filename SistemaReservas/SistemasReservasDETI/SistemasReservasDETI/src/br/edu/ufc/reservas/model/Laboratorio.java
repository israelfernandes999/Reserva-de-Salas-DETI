package br.edu.ufc.reservas.model;

public class Laboratorio extends Sala {
    public Laboratorio(String id, String nome, int capacidade) {
        super(id, nome, capacidade);
    }

    @Override
    public boolean permiteFinalidade(String finalidade) {
        return finalidade.equalsIgnoreCase("aula_pratica") || 
               finalidade.equalsIgnoreCase("pesquisa");
    }

    @Override
    public String getTipo() { return "LABORATORIO"; }

    @Override
    public String[] getFinalidadesPermitidas() {
        return new String[]{"Aula Prática"};
    }

}

