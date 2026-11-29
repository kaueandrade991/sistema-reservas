package org.example;

import org.example.dao.RecursoDAO;
import org.example.model.Recurso;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        RecursoDAO dao = new RecursoDAO();

        try {
            Recurso novo = new Recurso("Sala de Reunião A", 10);
            dao.inserir(novo);
            System.out.println("Inserido com id: " + novo.getId());

            novo.setCapacidade(12);
            dao.atualizar(novo);
            System.out.println("Atualizado: " + dao.buscarPorId(novo.getId()).get());

            for (Recurso r : dao.listar()) {
                System.out.println(r);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    }