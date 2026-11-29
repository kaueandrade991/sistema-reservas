package org.example.model;

import java.time.LocalDateTime;

public class Reserva {

    private int id;
    private int clienteId;
    private int recursoId;
    private LocalDateTime inicio;
    private LocalDateTime fim;
    private StatusReserva status;

    public Reserva() {
    }

    // Reserva nova: sem id (o banco gera) e já nasce ATIVA
    public Reserva(int clienteId, int recursoId, LocalDateTime inicio, LocalDateTime fim) {
        this.clienteId = clienteId;
        this.recursoId = recursoId;
        this.inicio = inicio;
        this.fim = fim;
        this.status = StatusReserva.ATIVA;
    }

    // Reserva lida do banco: tudo preenchido
    public Reserva(int id, int clienteId, int recursoId,
                   LocalDateTime inicio, LocalDateTime fim, StatusReserva status) {
        this.id = id;
        this.clienteId = clienteId;
        this.recursoId = recursoId;
        this.inicio = inicio;
        this.fim = fim;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }

    public int getRecursoId() { return recursoId; }
    public void setRecursoId(int recursoId) { this.recursoId = recursoId; }

    public LocalDateTime getInicio() { return inicio; }
    public void setInicio(LocalDateTime inicio) { this.inicio = inicio; }

    public LocalDateTime getFim() { return fim; }
    public void setFim(LocalDateTime fim) { this.fim = fim; }

    public StatusReserva getStatus() { return status; }
    public void setStatus(StatusReserva status) { this.status = status; }

    @Override
    public String toString() {
        return "Reserva{id=" + id + ", clienteId=" + clienteId + ", recursoId=" + recursoId
                + ", inicio=" + inicio + ", fim=" + fim + ", status=" + status + "}";
    }
}