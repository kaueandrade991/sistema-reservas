package org.example.dao;

import org.example.model.Recurso;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RecursoDAO {

    public void inserir(Recurso recurso) throws SQLException {
        String sql = "INSERT INTO recurso (nome, capacidade) VALUES (?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, recurso.getNome());
            stmt.setInt(2, recurso.getCapacidade());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    recurso.setId(rs.getInt(1));
                }
            }
        }
    }

    public List<Recurso> listar() throws SQLException {
        String sql = "SELECT id, nome, capacidade FROM recurso ORDER BY id";
        List<Recurso> recursos = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                recursos.add(new Recurso(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getInt("capacidade")
                ));
            }
        }
        return recursos;
    }

    public Optional<Recurso> buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, capacidade FROM recurso WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Recurso(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getInt("capacidade")
                    ));
                }
            }
        }
        return Optional.empty();
    }

    public void atualizar(Recurso recurso) throws SQLException {
        String sql = "UPDATE recurso SET nome = ?, capacidade = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, recurso.getNome());
            stmt.setInt(2, recurso.getCapacidade());
            stmt.setInt(3, recurso.getId());
            stmt.executeUpdate();
        }
    }

    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM recurso WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}