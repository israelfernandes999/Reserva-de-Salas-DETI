package br.edu.ufc.reservas.ui;

import br.edu.ufc.reservas.exception.ReservaException;
import br.edu.ufc.reservas.model.Reserva;
import br.edu.ufc.reservas.model.Sala;
import br.edu.ufc.reservas.service.SistemaReservasService;

import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class MainConsole {
    private static SistemaReservasService service = new SistemaReservasService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Sistema de Reservas UFC/DETI ===");
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n1. Listar Salas");
            System.out.println("2. Cadastrar Usuário");
            System.out.println("3. Nova Reserva");
            System.out.println("4. Listar Reservas");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            
            try {
                opcao = Integer.parseInt(scanner.nextLine());
                processarOpcao(opcao);
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida.");
            } catch (Exception e) {
                System.out.println("Erro inesperado: " + e.getMessage());
            }
        }
    }

    private static void processarOpcao(int opcao) {
        try {
            switch (opcao) {
                case 1:
                    System.out.println("--- Salas Disponíveis ---");
                    for (Sala s : service.listarSalas()) {
                        System.out.println(s);
                    }
                    break;
                case 2:
                    System.out.print("Matrícula: ");
                    String mat = scanner.nextLine();
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Setor/Curso: ");
                    String setor = scanner.nextLine();
                    service.cadastrarUsuario(nome, mat, setor);
                    System.out.println("Usuário cadastrado!");
                    break;
                case 3:
                    System.out.print("ID da Sala: ");
                    String idSala = scanner.nextLine();
                    System.out.print("Matrícula do Usuário: ");
                    String idUser = scanner.nextLine();
                    System.out.print("Início (dd/MM/yyyy HH:mm): ");
                    String inicio = scanner.nextLine();
                    System.out.print("Fim (dd/MM/yyyy HH:mm): ");
                    String fim = scanner.nextLine();
                    System.out.print("Finalidade (aula, palestra, reuniao, etc): ");
                    String finalidade = scanner.nextLine();

                    service.realizarReserva(idSala, idUser, inicio, fim, finalidade);
                    System.out.println("Reserva realizada com sucesso!");
                    break;
                case 4:
                    System.out.println("--- Reservas Cadastradas ---");
                    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
                    for (Reserva r : service.listarReservas()) {
                        System.out.printf("Sala: %s | User: %s | %s até %s | Motivo: %s%n",
                                r.getSala().getId(), r.getUsuario().getNome(),
                                r.getInicio().format(fmt), r.getFim().format(fmt),
                                r.getFinalidade());
                    }
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção desconhecida.");
            }
        } catch (ReservaException e) {
            System.out.println("ERRO DE NEGÓCIO: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("ERRO TÉCNICO: " + e.getMessage());
            e.printStackTrace();
        }
    }
}