package org.example.service;

import org.example.dao.ClienteDAO;
import org.example.dao.RecursoDAO;
import org.example.dao.ReservaDAO;
import org.example.model.Reserva;
import org.example.model.StatusReserva;

import java.sql.SQLException;
import java.time.LocalDateTime;

public class ReservaService {

    private final ReservaDAO reservaDAO = new ReservaDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final RecursoDAO recursoDAO = new RecursoDAO();

    public Reserva criar(int clienteId, int recursoId,
                         LocalDateTime inicio, LocalDateTime fim) throws SQLException {

        if (inicio == null || fim == null) {
            throw new RegraDeNegocioException("Informe o início e o fim da reserva.");
        }
        if (!fim.isAfter(inicio)) {
            throw new RegraDeNegocioException("O fim deve ser depois do início.");
        }
        if (inicio.isBefore(LocalDateTime.now())) {
            throw new RegraDeNegocioException("Não é possível reservar no passado.");
        }
        if (clienteDAO.buscarPorId(clienteId).isEmpty()) {
            throw new RegraDeNegocioException("Cliente não encontrado.");
        }
        if (recursoDAO.buscarPorId(recursoId).isEmpty()) {
            throw new RegraDeNegocioException("Recurso não encontrado.");
        }
        if (reservaDAO.existeConflito(recursoId, inicio, fim)) {
            throw new RegraDeNegocioException("O recurso já está reservado nesse horário.");
        }

        Reserva reserva = new Reserva(clienteId, recursoId, inicio, fim);
        reservaDAO.inserir(reserva);
        return reserva;
    }

    public void cancelar(int reservaId) throws SQLException {
        Reserva reserva = reservaDAO.buscarPorId(reservaId)
                .orElseThrow(() -> new RegraDeNegocioException("Reserva não encontrada."));

        if (reserva.getStatus() == StatusReserva.CANCELADA) {
            throw new RegraDeNegocioException("A reserva já está cancelada.");
        }
        reservaDAO.atualizarStatus(reservaId, StatusReserva.CANCELADA);
    }
}