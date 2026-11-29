package org.example;

import org.example.dao.ClienteDAO;
import org.example.dao.RecursoDAO;
import org.example.dao.ReservaDAO;
import org.example.model.Cliente;
import org.example.model.Recurso;
import org.example.model.Reserva;
import org.example.service.RegraDeNegocioException;
import org.example.service.ReservaService;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private static final Scanner scanner = new Scanner(System.in);
    private static final ClienteDAO clienteDAO = new ClienteDAO();
    private static final RecursoDAO recursoDAO = new RecursoDAO();
    private static final ReservaDAO reservaDAO = new ReservaDAO();
    private static final ReservaService reservaService = new ReservaService();

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInt("Escolha: ");
            try {
                executar(opcao);
            } catch (RegraDeNegocioException e) {
                System.out.println("Não foi possível: " + e.getMessage());
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Use dd/MM/aaaa HH:mm (ex.: 05/12/2026 14:00).");
            } catch (SQLException e) {
                if ("23505".equals(e.getSQLState())) {
                    System.out.println("Já existe um cadastro com esse e-mail.");
                } else {
                    System.out.println("Erro no banco de dados: " + e.getMessage());
                }
            }
        } while (opcao != 0);

        System.out.println("Até logo!");
    }

    private static void exibirMenu() {
        System.out.println();
        System.out.println("=== Sistema de Reservas ===");
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Cadastrar recurso");
        System.out.println("3 - Listar clientes");
        System.out.println("4 - Listar recursos");
        System.out.println("5 - Criar reserva");
        System.out.println("6 - Listar reservas");
        System.out.println("7 - Cancelar reserva");
        System.out.println("0 - Sair");
    }

    private static void executar(int opcao) throws SQLException {
        switch (opcao) {
            case 1 -> cadastrarCliente();
            case 2 -> cadastrarRecurso();
            case 3 -> clienteDAO.listar().forEach(System.out::println);
            case 4 -> recursoDAO.listar().forEach(System.out::println);
            case 5 -> criarReserva();
            case 6 -> reservaDAO.listar().forEach(System.out::println);
            case 7 -> cancelarReserva();
            case 0 -> { }
            default -> System.out.println("Opção inválida.");
        }
    }

    private static void cadastrarCliente() throws SQLException {
        String nome = lerTexto("Nome: ");
        String email = lerTexto("E-mail: ");
        if (nome.isEmpty() || email.isEmpty()) {
            throw new RegraDeNegocioException("Nome e e-mail são obrigatórios.");
        }
        Cliente cliente = new Cliente(nome, email);
        clienteDAO.inserir(cliente);
        System.out.println("Cliente cadastrado: " + cliente);
    }

    private static void cadastrarRecurso() throws SQLException {
        String nome = lerTexto("Nome do recurso: ");
        int capacidade = lerInt("Capacidade: ");
        if (nome.isEmpty() || capacidade <= 0) {
            throw new RegraDeNegocioException("Informe um nome e uma capacidade maior que zero.");
        }
        Recurso recurso = new Recurso(nome, capacidade);
        recursoDAO.inserir(recurso);
        System.out.println("Recurso cadastrado: " + recurso);
    }

    private static void criarReserva() throws SQLException {
        int clienteId = lerInt("ID do cliente: ");
        int recursoId = lerInt("ID do recurso: ");
        LocalDateTime inicio = LocalDateTime.parse(lerTexto("Início (dd/MM/aaaa HH:mm): "), FORMATO);
        LocalDateTime fim = LocalDateTime.parse(lerTexto("Fim (dd/MM/aaaa HH:mm): "), FORMATO);

        Reserva reserva = reservaService.criar(clienteId, recursoId, inicio, fim);
        System.out.println("Reserva criada: " + reserva);
    }

    private static void cancelarReserva() throws SQLException {
        int id = lerInt("ID da reserva: ");
        reservaService.cancelar(id);
        System.out.println("Reserva cancelada.");
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    private static int lerInt(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }
}