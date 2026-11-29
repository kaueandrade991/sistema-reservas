package org.example.dao;

import org.example.model.Reserva;
import org.example.model.StatusReserva;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ReservaDAO {

    public void inserir(Reserva reserva) throws SQLException {
        String sql = "INSERT INTO reserva (cliente_id, recurso_id, inicio, fim, status) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, reserva.getClienteId());
            stmt.setInt(2, reserva.getRecursoId());
            stmt.setTimestamp(3, Timestamp.valueOf(reserva.getInicio()));
            stmt.setTimestamp(4, Timestamp.valueOf(reserva.getFim()));
            stmt.setString(5, reserva.getStatus().name());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    reserva.setId(rs.getInt(1));
                }
            }
        }
    }

    public List<Reserva> listar() throws SQLException {
        String sql = "SELECT id, cliente_id, recurso_id, inicio, fim, status "
                + "FROM reserva ORDER BY inicio";
        List<Reserva> reservas = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                reservas.add(mapear(rs));
            }
        }
        return reservas;
    }

    public Optional<Reserva> buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, cliente_id, recurso_id, inicio, fim, status "
                + "FROM reserva WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapear(rs));
                }
            }
        }
        return Optional.empty();
    }

    public void atualizarStatus(int id, StatusReserva status) throws SQLException {
        String sql = "UPDATE reserva SET status = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status.name());
            stmt.setInt(2, id);
            stmt.executeUpdate();
        }
    }

    public boolean existeConflito(int recursoId, LocalDateTime inicio, LocalDateTime fim) throws SQLException {
        String sql = "SELECT 1 FROM reserva "
                + "WHERE recurso_id = ? AND status = 'ATIVA' "
                + "AND inicio < ? AND fim > ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, recursoId);
            stmt.setTimestamp(2, Timestamp.valueOf(fim));
            stmt.setTimestamp(3, Timestamp.valueOf(inicio));

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    private Reserva mapear(ResultSet rs) throws SQLException {
        return new Reserva(
                rs.getInt("id"),
                rs.getInt("cliente_id"),
                rs.getInt("recurso_id"),
                rs.getTimestamp("inicio").toLocalDateTime(),
                rs.getTimestamp("fim").toLocalDateTime(),
                StatusReserva.valueOf(rs.getString("status"))
        );
    }
}