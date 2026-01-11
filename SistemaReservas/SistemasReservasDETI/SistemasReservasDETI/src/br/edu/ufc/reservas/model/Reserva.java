package br.edu.ufc.reservas.model;

import java.time.LocalDateTime;

public class Reserva {
    private Sala sala;
    private Usuario usuario;
    private LocalDateTime inicio;
    private LocalDateTime fim;
    private String finalidade;

    public Reserva(Sala sala, Usuario usuario, LocalDateTime inicio, LocalDateTime fim, String finalidade) {
        this.sala = sala;
        this.usuario = usuario;
        this.inicio = inicio;
        this.fim = fim;
        this.finalidade = finalidade;
    }

    // Verifica sobreposição de horário
    public boolean conflitaCom(LocalDateTime outroInicio, LocalDateTime outroFim) {
        // Lógica: (StartA < EndB) e (StartB < EndA)
        return this.inicio.isBefore(outroFim) && outroInicio.isBefore(this.fim);
    }

    public Sala getSala() { return sala; }
    public Usuario getUsuario() { return usuario; }
    public LocalDateTime getInicio() { return inicio; }
    public LocalDateTime getFim() { return fim; }
    public String getFinalidade() { return finalidade; }
}