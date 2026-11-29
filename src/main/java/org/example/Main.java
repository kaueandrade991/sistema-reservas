package org.example;

import org.example.dao.ReservaDAO;
import org.example.model.Reserva;
import org.example.model.StatusReserva;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        ReservaDAO dao = new ReservaDAO();

        int clienteId = 3;
        int recursoId = 2;

        try {
            LocalDateTime inicio = LocalDateTime.now().plusDays(1).withHour(10).withMinute(0).withSecond(0).withNano(0);
            LocalDateTime fim = inicio.plusHours(1);

            Reserva nova = new Reserva(clienteId, recursoId, inicio, fim);
            dao.inserir(nova);
            System.out.println("Reserva criada: " + nova);

            boolean conflito = dao.existeConflito(recursoId, inicio.plusMinutes(30), fim.plusMinutes(30));
            System.out.println("Conflito às 10h30? " + conflito);

            boolean livre = dao.existeConflito(recursoId, fim, fim.plusHours(1));
            System.out.println("Conflito logo depois? " + livre);

            dao.atualizarStatus(nova.getId(), StatusReserva.CANCELADA);
            System.out.println("Depois de cancelar: " + dao.buscarPorId(nova.getId()).get());

            for (Reserva r : dao.listar()) {
                System.out.println(r);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}