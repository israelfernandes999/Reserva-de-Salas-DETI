package br.edu.ufc.reservas.model;

public class SalaReuniao extends Sala {
    public SalaReuniao(String id, String nome, int capacidade) {
        super(id, nome, capacidade);
    }

    @Override
    public boolean permiteFinalidade(String finalidade) {
        return finalidade.equalsIgnoreCase("reuniao") || 
               finalidade.equalsIgnoreCase("conselho");
    }

    @Override
    public String getTipo() { return "REUNIAO"; }
}