package br.edu.ufc.reservas.service;

import br.edu.ufc.reservas.exception.*;
import br.edu.ufc.reservas.model.*;
import br.edu.ufc.reservas.persistence.BancoDeDadosArquivos;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class SistemaReservasService {
    private List<Sala> salas = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Reserva> reservas = new ArrayList<>();
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public SistemaReservasService() {
        carregarDados();
    }

    // --- CARREGAMENTO INICIAL ---
    private void carregarDados() {
        // Carregar Salas (Simulado hardcoded para garantir os requisitos do enunciado, mas poderia vir de arquivo)
        salas.add(new Auditorio("S01", "Auditório Principal", 100));
        salas.add(new SalaReuniao("S02", "Sala de Reuniões A", 10));
        salas.add(new SalaSeminario("S03", "Sala Seminário 1", 40));
        salas.add(new SalaSeminario("S04", "Sala Seminário 2", 40));
        salas.add(new Laboratorio("L01", "Lab. Circuitos", 20));
        salas.add(new Laboratorio("L02", "Lab. Eletronica", 20));

        // Carregar Usuários do arquivo
        List<String> linhasUsr = BancoDeDadosArquivos.lerLinhas("usuarios.csv");
        for (String l : linhasUsr) {
            String[] partes = l.split(";");
            if (partes.length >= 3) 
                usuarios.add(new Usuario(partes[0], partes[1], partes[2]));
        }

        // Carregar Reservas do arquivo
        List<String> linhasRes = BancoDeDadosArquivos.lerLinhas("reservas.csv");
        for (String l : linhasRes) {
            try {
                String[] partes = l.split(";");
                // Formato: idSala;matricula;inicio;fim;finalidade
                Sala s = buscarSala(partes[0]);
                Usuario u = buscarUsuario(partes[1]);
                LocalDateTime ini = LocalDateTime.parse(partes[2], FMT);
                LocalDateTime fim = LocalDateTime.parse(partes[3], FMT);
                String fin = partes[4];
                if (s != null && u != null) {
                    reservas.add(new Reserva(s, u, ini, fim, fin));
                }
            } catch (Exception e) { /* Ignora linha corrompida */ }
        }
    }

    // --- MÉTODOS DE NEGÓCIO ---

    public void cadastrarUsuario(String nome, String matricula, String setor) throws IOException {
        Usuario u = new Usuario(matricula, nome, setor);
        usuarios.add(u);
        BancoDeDadosArquivos.salvarLinha("usuarios.csv", u.toCSV());
    }

    public void realizarReserva(String idSala, String matricula, String strInicio, String strFim, String finalidade) 
            throws ReservaException, IOException {
        
        Sala sala = buscarSala(idSala);
        Usuario usuario = buscarUsuario(matricula);
        
        if (sala == null) throw new ReservaException("Sala não encontrada.");
        if (usuario == null) throw new ReservaException("Usuário não encontrado.");

        LocalDateTime inicio = LocalDateTime.parse(strInicio, FMT);
        LocalDateTime fim = LocalDateTime.parse(strFim, FMT);

        if (fim.isBefore(inicio)) throw new ReservaException("Data final anterior à inicial.");

        // 1. Validação Polimórfica (Cada sala sabe suas regras)
//        if (!sala.permiteFinalidade(finalidade)) {
//            throw new RegraSalaException("Finalidade '" + finalidade + "' não permitida para " + sala.getTipo());
//        }

        // 2. Validação de Conflito de Horário
        for (Reserva r : reservas) {
            if (r.getSala().getId().equals(sala.getId()) && r.conflitaCom(inicio, fim)) {
                throw new ConflitoHorarioException("Conflito de horário com reserva existente.");
            }
        }

        // 3. Persistência e Memória
        Reserva novaReserva = new Reserva(sala, usuario, inicio, fim, finalidade);
        reservas.add(novaReserva);

        String linhaCSV = String.join(";", idSala, matricula, strInicio, strFim, finalidade);
        BancoDeDadosArquivos.salvarLinha("reservas.csv", linhaCSV);
    }

    public List<Sala> listarSalas() { return salas; }
    
    public List<Reserva> listarReservas() { return reservas; }

    private Sala buscarSala(String id) {
        return salas.stream().filter(s -> s.getId().equals(id)).findFirst().orElse(null);
    }
    
    private Usuario buscarUsuario(String matricula) {
        return usuarios.stream().filter(u -> u.getMatricula().equals(matricula)).findFirst().orElse(null);
    }

    // MÉTODO PARA BUSCAR SALAS DISPONÍVEIS

    public List<Sala> buscarSalasDisponiveis(String strInicio, String strFim) {
        LocalDateTime inicio = LocalDateTime.parse(strInicio, FMT);
        LocalDateTime fim = LocalDateTime.parse(strFim, FMT);

        List<Sala> disponiveis = new ArrayList<>();

        for (Sala sala : salas) {
            boolean ocupada = false;

            for (Reserva r : reservas) {
                if (r.getSala().getId().equals(sala.getId())
                        && r.conflitaCom(inicio, fim)) {
                    ocupada = true;
                    break;
                }
            }

            if (!ocupada) {
                disponiveis.add(sala);
            }
        }
        return disponiveis;
    }

}